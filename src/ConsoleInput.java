import java.util.Scanner;

/**
 * Utility class for validated console input.
 *
 * <p>All methods are static and the class cannot be instantiated. The read
 * methods loop until they receive acceptable input, so menus never crash on
 * malformed entries — invalid numbers and out-of-range values are rejected
 * with a message and re-prompted.
 */
public final class ConsoleInput {

    private ConsoleInput() {
    }

    /**
     * Prompts until the user enters an integer within the inclusive range.
     *
     * @param scanner reads a line of input
     * @param prompt  the prompt text printed before each attempt
     * @param minimum smallest accepted value
     * @param maximum largest accepted value
     * @return a valid integer in {@code [minimum, maximum]}
     */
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

    /**
     * Prompts until the user enters non-blank text.
     *
     * @param scanner reads a line of input
     * @param prompt  the prompt text printed before each attempt
     * @return the trimmed, non-empty input
     */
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

    /**
     * Reads one line of input and returns it trimmed; empty input is allowed.
     *
     * @param scanner reads a line of input
     * @param prompt  the prompt text printed once
     * @return the trimmed input, possibly empty
     */
    public static String readText(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    /**
     * Prints a message and waits for the user to press Enter.
     *
     * @param scanner reads the Enter keypress
     * @param message the prompt text printed before waiting
     */
    public static void pressEnter(Scanner scanner, String message) {
        System.out.print(message);
        scanner.nextLine();
    }
}
