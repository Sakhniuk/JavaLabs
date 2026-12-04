import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

public class Cache<K, V> {
    private static class Entry<V> {
        final V value;
        final long expiresAt;
        Entry(V value, long expiresAt) { this.value = value; this.expiresAt = expiresAt; }
        boolean isExpired() { return expiresAt != 0 && System.currentTimeMillis() > expiresAt; }
    }

    private final int maxSize;
    private final long ttlMillis;
    private final LinkedHashMap<K, Entry<V>> map;

    public Cache(int maxSize, long ttlMillis) {
        this.maxSize = maxSize;
        this.ttlMillis = ttlMillis;
        this.map = new LinkedHashMap<>(16, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<K, Entry<V>> eldest) {
                return size() > Cache.this.maxSize;
            }
        };
    }

    public void put(K key, V value) {
        if (key == null || value == null) throw new NullPointerException("Null not allowed");
        long expiresAt = ttlMillis > 0 ? System.currentTimeMillis() + ttlMillis : 0;
        map.put(key, new Entry<>(value, expiresAt));
    }

    public void putAll(Map<? extends K, ? extends V> m) {
        for (Map.Entry<? extends K, ? extends V> entry : m.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    public V get(K key) {
        if (key == null) throw new NullPointerException("Null not allowed");
        Entry<V> e = map.get(key);
        if (e == null) return null;
        if (e.isExpired()) { map.remove(key); return null; }
        return e.value;
    }

    public int size() { return map.size(); }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Демонстрація Generics та Wildcards ===");

        MyList<Number> list = new MyArrayList<>();
        list.add(10);
        list.add(20.5);

        java.util.List<Integer> ints = java.util.Arrays.asList(30, 40);
        list.addAll(ints);
        System.out.println("MyArrayList (Number): size = " + list.size());

        MyLinkedHashSet<Number> set = new MyLinkedHashSet<>();
        set.add(100);
        set.add(200.0);

        System.out.println("Set contains [100, 200]: " + set.containsAll(ints));
        System.out.println("Set contains [100, 200.0]: " +
                set.containsAll(java.util.Arrays.asList(100, 200.0)));

        Cache<String, Integer> cache = new Cache<>(3, 500);
        Map<String, Integer> initialData = new java.util.HashMap<>();
        initialData.put("A", 1);
        initialData.put("B", 2);

        cache.putAll(initialData);
        System.out.println("Cache size after putAll: " + cache.size());
        System.out.println("Cache get(A): " + cache.get("A"));
    }
}