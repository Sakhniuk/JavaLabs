import java.util.Arrays;
import java.util.concurrent.ThreadLocalRandom;

class RingBuffer<T> {
    private final Object[] items;
    private int head = 0;
    private int tail = 0;
    private int count = 0;

    public RingBuffer(int capacity) {
        this.items = new Object[capacity];
    }

    public synchronized void put(T item) throws InterruptedException {
        while (count == items.length) {
            wait();
        }
        items[tail] = item;
        tail = (tail + 1) % items.length;
        count++;
        notifyAll();
    }

    @SuppressWarnings("unchecked")
    public synchronized T take() throws InterruptedException {
        while (count == 0) {
            wait();
        }
        T item = (T) items[head];
        head = (head + 1) % items.length;
        count--;
        notifyAll();
        return item;
    }
}

public class RingBufferTask {
    private static final RingBuffer<String> buffer1 = new RingBuffer<>(10);
    private static final RingBuffer<String> buffer2 = new RingBuffer<>(10);

    public static void main(String[] args) throws InterruptedException {
        for (int i = 1; i <= 5; i++) {
            final int threadId = i;
            Thread producer = new Thread(() -> {
                try {
                    while (true) {
                        int msgId = ThreadLocalRandom.current().nextInt(1000);
                        String msg = "Потік № " + threadId + " згенерував повідомлення " + msgId;
                        buffer1.put(msg);
                        Thread.sleep(10);
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
            producer.setDaemon(true);
            producer.start();
        }

        for (int i = 1; i <= 2; i++) {
            final int translatorId = i;
            Thread translator = new Thread(() -> {
                try {
                    while (true) {
                        String original = buffer1.take();
                        String translated = original.replace("згенерував", "переклав");
                        buffer2.put(translated);
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
            translator.setDaemon(true);
            translator.start();
        }

        System.out.println(" Початок читання з другого буфера ");
        for (int i = 0; i < 100; i++) {
            String msg = buffer2.take();
            System.out.println((i + 1) + ": " + msg);
        }
        System.out.println(" Кінець ");

    }
}