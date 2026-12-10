import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicLong;

public class ParallelMonteCarloPi {

    public static void main(String[] args) {
        if (args.length != 1) {
            System.err.println("Usage: java ParallelMonteCarloPi <num_threads>");
            System.exit(1);
        }

        int threads;
        try {
            threads = Integer.parseInt(args[0]);
            if (threads <= 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            System.err.println("Error: threads must be a positive integer.");
            return;
        }

        final long iterations = 1_000_000_000L;
        AtomicLong pointsInCircle = new AtomicLong(0);
        long startTime = System.nanoTime();

        Thread[] workers = new Thread[threads];
        long iterationsPerThread = iterations / threads;
        long remainder = iterations % threads;

        for (int i = 0; i < threads; i++) {
            final long myIterations = iterationsPerThread + (i < remainder ? 1 : 0);

            workers[i] = new Thread(() -> {
                long localCount = 0;
                ThreadLocalRandom rand = ThreadLocalRandom.current();
                for (long j = 0; j < myIterations; j++) {
                    double x = rand.nextDouble();
                    double y = rand.nextDouble();
                    if (x * x + y * y <= 1.0) {
                        localCount++;
                    }
                }
                pointsInCircle.addAndGet(localCount);
            });
            workers[i].start();
        }

        for (Thread t : workers) {
            try {
                t.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Program was interrupted.");
                return;
            }
        }

        long endTime = System.nanoTime();
        double pi = 4.0 * pointsInCircle.get() / iterations;
        double timeMs = (endTime - startTime) / 1_000_000.0;

        System.out.printf("PI is %.5f%n", pi);
        System.out.println("THREADS " + threads);
        System.out.printf("ITERATIONS %,d%n", iterations);
        System.out.printf("TIME %.2fms%n", timeMs);
    }
}