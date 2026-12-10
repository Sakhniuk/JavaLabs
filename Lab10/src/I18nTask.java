import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Scanner;

public class I18nTask {
    private static ResourceBundle bundle;
    private static Locale currentLocale = new Locale("uk");

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        loadBundle();

        while (true) {
            System.out.println("\n / " + bundle.getString("menu.title") + " /");
            System.out.println("1. " + bundle.getString("menu.option1"));
            System.out.println("2. " + bundle.getString("menu.option2"));
            System.out.println("0. " + bundle.getString("menu.exit"));
            System.out.print("> ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    calculateFactorial(scanner);
                    break;
                case "2":
                    changeLanguage(scanner);
                    break;
                case "0":
                    System.out.println("Bye!");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void loadBundle() {
        bundle = ResourceBundle.getBundle("location.messages", currentLocale);
    }

    private static void calculateFactorial(Scanner scanner) {
        System.out.print(bundle.getString("prompt.number") + " ");
        try {
            int num = Integer.parseInt(scanner.nextLine());
            if (num < 0) throw new IllegalArgumentException();

            long res = 1;
            for (int i = 1; i <= num; i++) res *= i;
            System.out.println(bundle.getString("result.factorial") + " " + res);
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid integer.");
        } catch (IllegalArgumentException e) {
            System.out.println(bundle.getString("error.negative"));
        }
    }

    private static void changeLanguage(Scanner scanner) {
        System.out.println("1. Українська");
        System.out.println("2. English");
        System.out.println("3. Deutsch");
        System.out.print("> ");
        String langChoice = scanner.nextLine();

        switch (langChoice) {
            case "1":
                currentLocale = new Locale("uk");
                break;
            case "2":
                currentLocale = new Locale("en");
                break;
            case "3":
                currentLocale = new Locale("de");
                break;
            default:
                System.out.println("Invalid language.");
                return;
        }

        loadBundle();
        System.out.println(bundle.getString("lang.changed"));
    }
}