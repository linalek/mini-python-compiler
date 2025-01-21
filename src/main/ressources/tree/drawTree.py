import sys
from graphviz import Digraph

class TreeNode:
    def __init__(self, name):
        self.name = name
        self.children = []
        self.id = id(self)  # ID unique pour chaque instance

    def add_child(self, child):
        self.children.append(child)

    def display(self, graph):
        # Si le nœud est une feuille, applique un style différent
        if not self.children:
            # Nœud sans contour (ou avec contour blanc)
            graph.node(str(self.id), self.name, style='filled', color='white', fontcolor='black')
        else:
            # Nœud normal
            graph.node(str(self.id), self.name)

        for child in self.children:
            graph.edge(str(self.id), str(child.id))  # Établit un lien entre les nœuds via leurs IDs
            child.display(graph)


def parse_tree(file_path):
    with open(file_path, 'r') as file:
        lines = file.readlines()

    root = None
    stack = []

    for line in lines:
        line = line.rstrip()  # Supprime les espaces et sauts de ligne inutiles
        if not line:  # Ignore les lignes vides
            continue

        indent_level = len(line) - len(line.lstrip())
        node_name = line.strip()
        node = TreeNode(node_name)

        if not stack:
            # Si la pile est vide, c'est la racine
            root = node
            stack.append((node, indent_level))
        else:
            # Trouve le parent dans la pile
            while stack and stack[-1][1] >= indent_level:
                stack.pop()

            if stack:
                parent_node, _ = stack[-1]
                parent_node.add_child(node)

            stack.append((node, indent_level))

    return root

if __name__ == "__main__":
    if len(sys.argv) != 2:
        print("Usage: python3 drawTree.py <fichier>")
        sys.exit(1)

    file_path = sys.argv[1]

    try:
        tree = parse_tree(file_path)
        if tree:
            graph = Digraph(format='png')
            tree.display(graph)
            graph.render('src/main/ressources/tree/tree')
            print("Arbre sauvegardé sous : 'src/main/ressources/tree/tree.png'.")
        else:
            print("L'arbre ne peut pas être construit.")

    except FileNotFoundError:
        print(f"Erreur: Fichier '{file_path}' introuvable.")
        sys.exit(1)
