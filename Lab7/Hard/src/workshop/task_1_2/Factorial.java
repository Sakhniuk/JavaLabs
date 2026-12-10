package workshop.task_1_2;

import java.util.stream.LongStream;

public class Factorial {

    public static long factorial(long i) {
        if (i < 0) throw new IllegalArgumentException("i must be >= 0");
        if (i <= 1) return 1;
        return LongStream.rangeClosed(2, i)
                .reduce(1L, (a, b) -> a * b);
    }
}