import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("1. ТЕСТУВАННЯ MyArrayList ТА MyLinkedList");

        MyList<Number> arrayList = new MyArrayList<>();
        MyList<Number> linkedList = new MyLinkedList<>();

        arrayList.add(10);
        arrayList.add(20.5);

        List<Integer> integers = Arrays.asList(30, 40);
        arrayList.addAll(integers);
        arrayList.add(1, 15);

        System.out.println("MyArrayList розмір: " + arrayList.size());
        System.out.println("Елемент за індексом 2: " + arrayList.get(2));
        System.out.println("Індекс елемента 40: " + arrayList.indexOf(40));

        linkedList.addAll(integers);
        linkedList.add(0, 5);
        System.out.println("MyLinkedList розмір: " + linkedList.size());
        System.out.println("Елемент за індексом 0: " + linkedList.get(0));

        System.out.println();

        System.out.println("2. ТЕСТУВАННЯ MyLinkedHashSet");

        MyLinkedHashSet<String> set = new MyLinkedHashSet<>();
        set.add("banana");
        set.add("apple");
        set.add("cherry");
        set.add("apple");

        System.out.println("Розмір сету: " + set.size());
        System.out.println("Чи містить 'apple': " + set.contains("apple"));

        List<String> checkList = Arrays.asList("banana", "cherry");
        System.out.println("Чи містить усі елементи з [banana, cherry]: " + set.containsAll(checkList));

        System.out.print("Елементи сету (порядок вставки): ");
        for (String s : set) {
            System.out.print(s + " ");
        }
        System.out.println("\n");

        System.out.println("3. ТЕСТУВАННЯ КЕШУ (Cache)");

        Cache<String, Integer> cache = new Cache<>(3, 500);

        Map<String, Integer> initialData = new HashMap<>();
        initialData.put("A", 1);
        initialData.put("B", 2);
        cache.putAll(initialData);

        System.out.println("Після putAll розмір кешу: " + cache.size());
        System.out.println("Отримуємо A: " + cache.get("A"));

        cache.put("C", 3);
        cache.put("D", 4);
        System.out.println("Після додавання D, отримуємо B: " + cache.get("B"));

        try {
            cache.put(null, 5);
        } catch (NullPointerException e) {
            System.out.println("Спроба додати null-ключ -> NullPointerException (ОК)");
        }

        System.out.println("Чекаємо 600 мс...");
        Thread.sleep(600);
        System.out.println("Отримуємо A після спливання TTL: " + cache.get("A"));
        System.out.println("Розмір кешу після спливання: " + cache.size());
    }
}