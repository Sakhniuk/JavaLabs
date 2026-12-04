import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class MyLinkedHashSet<E> implements Iterable<E> {
    private static class Entry<E> {
        final E key;
        final int hash;
        Entry<E> next;
        Entry<E> before, after;
        Entry(E key, int hash, Entry<E> next) {
            this.key = key; this.hash = hash; this.next = next;
        }
    }

    private Entry<E>[] table;
    private int size;
    private Entry<E> head, tail;

    @SuppressWarnings("unchecked")
    public MyLinkedHashSet() {
        table = new Entry[16];
    }

    private int hash(Object key) {
        int h = key.hashCode();
        return h ^ (h >>> 16);
    }

    public boolean add(E e) {
        if (e == null) throw new NullPointerException();
        int h = hash(e);
        int i = h & (table.length - 1);

        for (Entry<E> p = table[i]; p != null; p = p.next) {
            if (p.hash == h && p.key.equals(e)) return false;
        }

        Entry<E> newEntry = new Entry<>(e, h, table[i]);
        table[i] = newEntry;

        if (tail == null) head = tail = newEntry;
        else { newEntry.before = tail; tail.after = newEntry; tail = newEntry; }
        size++;
        return true;
    }

    public boolean addAll(Collection<? extends E> c) {
        boolean modified = false;
        for (E e : c) {
            if (add(e)) modified = true;
        }
        return modified;
    }

    public boolean contains(Object o) {
        if (o == null) return false;
        int h = hash(o);
        int i = h & (table.length - 1);
        for (Entry<E> p = table[i]; p != null; p = p.next) {
            if (p.hash == h && p.key.equals(o)) return true;
        }
        return false;
    }

    public boolean containsAll(Collection<?> c) {
        for (Object e : c) {
            if (!contains(e)) return false;
        }
        return true;
    }

    public boolean remove(Object o) {
        if (o == null) return false;
        int h = hash(o);
        int i = h & (table.length - 1);
        Entry<E> prev = null;
        Entry<E> p = table[i];
        while (p != null) {
            if (p.hash == h && p.key.equals(o)) {
                if (prev == null) table[i] = p.next;
                else prev.next = p.next;

                if (p.before == null) head = p.after;
                else p.before.after = p.after;
                if (p.after == null) tail = p.before;
                else p.after.before = p.before;

                size--;
                return true;
            }
            prev = p;
            p = p.next;
        }
        return false;
    }

    public int size() { return size; }

    @Override
    public Iterator<E> iterator() {
        return new Iterator<E>() {
            Entry<E> current = head;
            @Override public boolean hasNext() { return current != null; }
            @Override public E next() {
                if (current == null) throw new NoSuchElementException();
                E val = current.key;
                current = current.after;
                return val;
            }
        };
    }
}