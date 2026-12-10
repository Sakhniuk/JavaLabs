import java.lang.reflect.Field;
import java.util.Scanner;

public class ReflectionTask {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String literalStr = "Hello";
        System.out.println(" Літерал ");
        System.out.println("До зміни: " + literalStr);
        String newValueLiteral = "World";
        changeStringValue(literalStr, newValueLiteral);
        System.out.println("Після зміни: " + literalStr);

        System.out.println("\n Введення з клавіатури ");
        System.out.print("Введіть початковий рядок: ");
        String userStr = scanner.nextLine();
        System.out.println("До зміни: " + userStr);

        System.out.print("Введіть нове значення: ");
        String newValueUser = scanner.nextLine();
        changeStringValue(userStr, newValueUser);
        System.out.println("Після зміни: " + userStr);

        scanner.close();
    }

    private static void changeStringValue(String str, String newValue) {
        try {
            Field valueField = String.class.getDeclaredField("value");
            valueField.setAccessible(true);

            if (valueField.getType() == char[].class) {
                valueField.set(str, newValue.toCharArray());
            } else if (valueField.getType() == byte[].class) {

                valueField.set(str, newValue.getBytes(java.nio.charset.StandardCharsets.UTF_8));
            }
        } catch (NoSuchFieldException | IllegalAccessException e) {
            System.err.println("Помилка рефлексії: " + e.getMessage());
        }
    }
}