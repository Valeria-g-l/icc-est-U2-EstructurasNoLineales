import trees.IntTree;

public class App {
    public static void main(String[] args) throws Exception {
        runIntTree();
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
        System.out.println("Tamanio:");
        System.out.println(intTree.size());
    }
}
