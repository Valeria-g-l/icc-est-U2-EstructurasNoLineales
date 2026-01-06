package trees;

import models.Person;
import nodes.Node;

public class Tree<T extends Comparable<T>> {
    private Node<T> root;

    public Tree() {
        root = null;
    }

    public void insert(T value) {
        root = insertRecursive(root, value);

    }

    public Node<T> insertRecursive(Node<T> current, T value) {
        if (current == null) {
            return new Node<>(value);
        }
        if (value.compareTo(current.getValue()) < 0) {
            current.setLeft(insertRecursive(current.getLeft(), value));
        } else if (value.compareTo(current.getValue()) > 0) {
            current.setRight(insertRecursive(current.getRight(), value));
        }
        return current;
    }

    public void inOrder() {
        inOrderRecursive(root);
    }

    private void inOrderRecursive(Node<T> node) {
        if (node != null) {
            inOrderRecursive(node.getLeft());
            System.out.println(node.getValue());
            inOrderRecursive(node.getRight());
        }
    }

    public Person searchByAge(int age) {
        return searchByAgeRecursive(root, age);
    }

    private Person searchByAgeRecursive(Node<T> node, int age) {
        if (node != null) {
            Person result = searchByAgeRecursive(node.getLeft(), age);
            if (result != null) {
                return result;
            }
            T value = node.getValue();
            if (value instanceof Person) {
                Person person = (Person) value;
                if (person.getEdad() == age) {
                    return person;
                }
            }
            return searchByAgeRecursive(node.getRight(), age);
        }
        return null;
    }

    public T search(T value){
        return searchRecursive(root,value);
    }

    private T searchRecursive(Node<T> root2, T value){
        if(root2 == null){
            return null;
        }
        if(value.compareTo(root2.getValue()) == 0){
            return root2.getValue();
        }
        if(value.compareTo(root2.getValue()) < 0){
            return searchRecursive(root2.getLeft(), value);
        }
        return searchRecursive(root2.getRight(), value);
    }

}