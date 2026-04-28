class Nodo<E> {
    E data;
    Nodo<E> left;
    Nodo<E> right;

    public Nodo(E data) {
        this.data = data;
        left = null;
        right = null;
    }
}