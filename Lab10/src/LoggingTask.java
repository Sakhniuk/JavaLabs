import java.io.IOException;
import java.util.logging.*;

public class LoggingTask {
    private static final Logger logger = Logger.getLogger(LoggingTask.class.getName());

    public static void main(String[] args) {
        setupLogger();

        try {
            logger.info("Програма запущена.");
            logger.fine("Це повідомлення рівня FINE (не буде виведено в консоль, але буде у файлі).");

            int number = 5;
            logger.info("Обчислюємо факторіал для числа: " + number);
            long result = factorial(number);
            logger.info("Результат: " + result);

            logger.warning("Спроба обчислити факторіал від'ємного числа:");
            factorial(-3);

        } catch (IllegalArgumentException e) {
            logger.severe("Помилка: " + e.getMessage());
        } finally {
            logger.info("Програма завершила роботу.");
        }
    }

    public static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Число не може бути від'ємним");
        }
        long res = 1;
        for (int i = 1; i <= n; i++) {
            res *= i;
        }
        return res;
    }

    private static void setupLogger() {
        try {
            ConsoleHandler consoleHandler = new ConsoleHandler();
            consoleHandler.setLevel(Level.INFO);
            logger.addHandler(consoleHandler);

            FileHandler fileHandler = new FileHandler("app.log", true);
            fileHandler.setLevel(Level.FINE);
            fileHandler.setFormatter(new SimpleFormatter());
            logger.addHandler(fileHandler);

            logger.setLevel(Level.FINE);

            logger.setUseParentHandlers(false);

        } catch (IOException e) {
            System.err.println("Не вдалося налаштувати файловий логер: " + e.getMessage());
        }
    }
}