import java.util.Collection;

public class MyLinkedList<E> implements MyList<E> {
    private static class Node<E> {
        E item;
        Node<E> prev, next;
        Node(Node<E> prev, E element, Node<E> next) {
            this.item = element; this.prev = prev; this.next = next;
        }
    }

    private Node<E> first, last;
    private int size;

    private Node<E> node(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
        if (index < (size >> 1)) {
            Node<E> x = first;
            for (int i = 0; i < index; i++) x = x.next;
            return x;
        } else {
            Node<E> x = last;
            for (int i = size - 1; i > index; i--) x = x.prev;
            return x;
        }
    }

    private void linkLast(E e) {
        Node<E> l = last;
        Node<E> newNode = new Node<>(l, e, null);
        last = newNode;
        if (l == null) first = newNode;
        else l.next = newNode;
        size++;
    }

    @Override
    public void add(E e) { linkLast(e); }

    @Override
    public void add(int index, E element) {
        if (index == size) linkLast(element);
        else {
            Node<E> succ = node(index);
            Node<E> pred = succ.prev;
            Node<E> newNode = new Node<>(pred, element, succ);
            succ.prev = newNode;
            if (pred == null) first = newNode;
            else pred.next = newNode;
            size++;
        }
    }

    @Override
    public boolean addAll(Collection<? extends E> c) {
        for (E e : c) linkLast(e);
        return !c.isEmpty();
    }

    @Override
    public boolean addAll(int index, Collection<? extends E> c) {
        if (index == size) return addAll(c);
        Node<E> succ = node(index);
        for (E e : c) {
            Node<E> pred = succ.prev;
            Node<E> newNode = new Node<>(pred, e, succ);
            succ.prev = newNode;
            if (pred == null) first = newNode;
            else pred.next = newNode;
            size++;
        }
        return !c.isEmpty();
    }

    @Override
    public E get(int index) { return node(index).item; }

    @Override
    public E remove(int index) {
        Node<E> x = node(index);
        E element = x.item;
        Node<E> next = x.next;
        Node<E> prev = x.prev;

        if (prev == null) first = next;
        else { prev.next = next; x.prev = null; }

        if (next == null) last = prev;
        else { next.prev = prev; x.next = null; }

        x.item = null;
        size--;
        return element;
    }

    @Override
    public void set(int index, E element) { node(index).item = element; }

    @Override
    public int indexOf(Object o) {
        int index = 0;
        for (Node<E> x = first; x != null; x = x.next) {
            if (o.equals(x.item)) return index;
            index++;
        }
        return -1;
    }

    @Override
    public int size() { return size; }

    @Override
    public Object[] toArray() {
        Object[] result = new Object[size];
        int i = 0;
        for (Node<E> x = first; x != null; x = x.next) result[i++] = x.item;
        return result;
    }
}