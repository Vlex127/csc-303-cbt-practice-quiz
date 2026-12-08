import java.util.Scanner;

/**
 * Validated console input helpers. The read methods re-prompt until the
 * input is acceptable, so bad input never crashes a menu.
 */
public final class ConsoleInput {
    private ConsoleInput() {
    }

    // Reads an int in [minimum, maximum]; re-prompts on bad input.
    public static int readInt(Scanner scanner, String prompt, int minimum, int maximum) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            try {
                int value = Integer.parseInt(input);
                if (value >= minimum && value <= maximum) {
                    return value;
                }
            } catch (NumberFormatException ignored) {
                System.out.println("Please enter a valid number.");
                continue;
            }

            System.out.println("Please enter a number from " + minimum + " to " + maximum + ".");
        }
    }

    // Reads non-blank text; re-prompts on empty input.
    public static String readRequiredText(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("This field cannot be empty.");
        }
    }

    public static String readText(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    public static void pressEnter(Scanner scanner, String message) {
        System.out.print(message);
        scanner.nextLine();
    }
}
