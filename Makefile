# Chemins
SRC_DIR = src/main/java
BIN_DIR = out

# Nom du fichier principal
MAIN_CLASS = Main
MAIN_PATH = $(SRC_DIR)/$(MAIN_CLASS).java

# Cibles par défaut
.DEFAULT_GOAL := run

# Commande pour compiler
compile:
	@mkdir -p $(BIN_DIR)
	@javac -d $(BIN_DIR) $(SRC_DIR)/compiler/*.java $(SRC_DIR)/terminaux/*.java $(SRC_DIR)/non_terminaux/*.java $(MAIN_PATH)

# Commande pour exécuter
execute:
	@java -cp $(BIN_DIR) $(MAIN_CLASS)

# Commande pour tout faire
run : compile execute

# Nettoyer
clean:
	@rm -rf $(BIN_DIR)
	@echo "Nettoyage terminé.\n"
