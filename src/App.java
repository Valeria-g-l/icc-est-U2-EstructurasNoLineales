import graphs.Graph;
import models.Person;
import nodes.Node;
import trees.IntTree;
import trees.Tree;

public class App {
    public static void main(String[] args) throws Exception {
        // runIntTree();
        // runTree();
        runGraph();
    }

    private static void runTree() {
        Tree<Person> tree = new Tree<Person>();
        tree.insert(new Person("Pablo", 21));
        tree.insert(new Person("Maria", 23));
        tree.insert(new Person("Ana", 25));
        tree.insert(new Person("Pedro", 23));
        tree.insert(new Person("Luis", 19));
        tree.inOrder();

        Person findPerson = tree.searchByAge(21);
        if (findPerson != null) {
            System.out.println("Persona encontrada: " + findPerson);
        } else {
            System.out.println("Persona no encontrada con esa edad.");
        }
    }

    private static void runIntTree() {
        IntTree intTree = new trees.IntTree();
        intTree.insert(10);
        intTree.insert(5);
        intTree.insert(3);
        intTree.insert(15);

        System.out.println("Recorrido PreOrden:");
        intTree.preOrder();
        System.out.println();
        System.out.println("Recorrido PosOrden:");
        intTree.posOrder();
        System.out.println();
        System.out.println("Recorrido InOrden:");
        intTree.inOrder();
        System.out.println();
        System.out.println("Tamaño:");
        System.out.println(intTree.size());
    }

    private static void runGraph() {
        Graph<String> graph = new Graph<>();

        Node<String> nA = new Node<>("A");
        Node<String> nB = new Node<>("B");
        Node<String> nC = new Node<>("C");
        Node<String> nD = new Node<>("D");

        graph.addNode(nA);
        graph.addEdge(nA, nB);
        graph.addEdge(nA, nC);
        graph.addEdge(nB, nD);
        graph.addEdge(nC, nD);

        graph.printGraph();

        // Conectados de A
        System.out.println("Nodos conectados a A:");
        for (Node<String> neighbor : graph.getNeighbors(nA)) {
            System.out.println(neighbor);
        }
    }
}
