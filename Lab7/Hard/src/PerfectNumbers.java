import java.util.Scanner;
import java.util.function.IntPredicate;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class PerfectNumbers {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Введіть верхню межу N: ");
            int n = Integer.parseInt(sc.nextLine().trim());
            if (n < 1) throw new IllegalArgumentException("N має бути додатним.");

            IntPredicate isPerfect = x -> x > 1 &&
                    IntStream.rangeClosed(1, x / 2)
                            .filter(d -> x % d == 0)
                            .sum() == x;

            java.util.function.IntFunction<java.util.List<Integer>> divisors =
                    x -> IntStream.rangeClosed(1, x / 2)
                            .filter(d -> x % d == 0)
                            .boxed()
                            .collect(Collectors.toList());

            var result = IntStream.rangeClosed(1, n)
                    .filter(isPerfect)
                    .boxed()
                    .collect(Collectors.toList());

            System.out.println("Досконалі числа в [1; " + n + "]: " + result);

            result.forEach(x ->
                    System.out.println(x + " = " +
                            divisors.apply(x).stream()
                                    .map(String::valueOf)
                                    .collect(Collectors.joining(" + "))));

        } catch (NumberFormatException e) {
            System.out.println("Помилка: введіть ціле число.");
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }
}