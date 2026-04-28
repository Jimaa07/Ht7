public class BinaryTree<E extends Comparable<E>> {
    private Nodo<E> root;

    public void insert(E data) {
        root = insertRec(root, data);
    }

    private Nodo<E> insertRec(Nodo<E> node, E data) {
        if (node == null) {
            return new Nodo<>(data);
        }

        if (data.compareTo(node.data) < 0) {
            node.left = insertRec(node.left, data);
        } else {
            node.right = insertRec(node.right, data);
        }

        return node;
    }

    public E search(E data) {
        return searchRec(root, data);
    }

    private E searchRec(Nodo<E> node, E data) {
        if (node == null) return null;

        if (data.compareTo(node.data) == 0) return node.data;

        if (data.compareTo(node.data) < 0)
            return searchRec(node.left, data);
        else
            return searchRec(node.right, data);
    }

    public void inOrder() {
        inOrderRec(root);
    }

    private void inOrderRec(Nodo<E> node) {
        if (node != null) {
            inOrderRec(node.left);
            System.out.println(node.data);
            inOrderRec(node.right);
        }
    }
}