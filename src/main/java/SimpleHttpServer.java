import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;
import compiler.Compiler;
import compiler.ErrorException;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;

public class SimpleHttpServer {

    public static void main(String[] args) throws IOException {
        // Créez un serveur HTTP sur le port 8080
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        // Route pour l'interface HTML (fichiers statiques)
        server.createContext("/", exchange -> {
            // Récupération du chemin demandé
            String path = exchange.getRequestURI().getPath();
            if (path.equals("/")) path = "/index.html"; // Redirection vers index.html par défaut

            try {
                // Construire le chemin vers le fichier dans 'ressources'
                String filePath = "src/main/ressources" + path;
                byte[] fileBytes = Files.readAllBytes(Paths.get(filePath));

                // Envoyer la réponse HTTP avec le fichier
                exchange.sendResponseHeaders(200, fileBytes.length);
                OutputStream os = exchange.getResponseBody();
                os.write(fileBytes);
                os.close();
            } catch (IOException e) {
                // Fichier non trouvé (404)
                exchange.sendResponseHeaders(404, -1);
            }
        });

        // Route pour l'endpoint /compile
        server.createContext("/compile", exchange -> {
            if ("POST".equals(exchange.getRequestMethod())) {
                // Récupération du contenu de la requête (le code source)
                String requestBody = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);

                // Appel de la méthode compile
                List<ErrorException> errors = Compiler.compile(requestBody);
                System.out.println(errors);
                // Préparation de la réponse
                String response;
                if (errors.isEmpty()) {
                    // Succès : retourne le chemin de l'image générée
                    response = "{ \"success\": true, \"imagePath\": \"tree/tree.png\" }";
                } else {
                    // Échec : retourne les erreurs
                    response = "{ \"success\": false, \"errors\": [";
                    response += errors.stream()
                            .map(err -> String.format("{ \"line\": %d, \"message\": \"%s\" }", err.getLine(), err.getMessage()))
                            .collect(Collectors.joining(","));
                    response += "] }";
                }

                // Envoi de la réponse
                exchange.getResponseHeaders().add("Content-Type", "application/json");
                exchange.sendResponseHeaders(200, response.getBytes().length);
                OutputStream os = exchange.getResponseBody();
                os.write(response.getBytes());
                os.close();
            } else {
                // Réponse pour les autres méthodes HTTP
                String response = "Méthode non supportée";
                exchange.sendResponseHeaders(405, response.getBytes().length);
                OutputStream os = exchange.getResponseBody();
                os.write(response.getBytes());
                os.close();
            }
        });

        // Démarrez le serveur
        server.setExecutor(null); // Utilise le thread pool par défaut
        server.start();
        System.out.println("Compilateur démarré et opérationnel sur http://localhost:8080");
    }
}
