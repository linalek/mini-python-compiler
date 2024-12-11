import sys
from graphviz import Digraph

class TreeNode:
    def __init__(self, name):
        self.name = name
        self.children = []
    
    def add_child(self, child):
        self.children.append(child)
    
    def display(self, graph):
        graph.node(self.name)
        for child in self.children:
            graph.edge(self.name, child.name)
            child.display(graph)

def parse_tree(file_path):
    with open(file_path, 'r') as file:
        lines = file.readlines()
    root = None
    stack = []
    for line in lines:
        indent_level = len(line) - len(line.lstrip())
        node_name = line.strip()
        node = TreeNode(node_name)
        if not stack:
            root = node
            stack.append((node, indent_level))
        else:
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
            graph.render('arbre')
            print("Arbre sauvegardé sous : 'arbre.png'.")
        else:
            print("L'arbre ne peut pas être construit.")
           
    except FileNotFoundError:
        print(f"Erreur: Fichier '{file_path}' introuvable.")
        sys.exit(1)