import java.util.Scanner;

public class SafeInput {
    public static String getNonZeroLenString(Scanner console, String prompt) {
        while (true) {
            System.out.print(prompt + ": ");
            String input = console.nextLine();
            if (!input.trim().isEmpty()) {
                return input;
            }
            System.out.println("Enter some text.");
        }
    }

    public static String getRegExString(Scanner console, String prompt, String regEx) {
        while (true) {
            System.out.print(prompt + ": ");
            String input = console.nextLine().trim();
            if (input.matches(regEx)) {
                return input;
            }
            System.out.println("Invalid entry. Try again.");
        }
    }

    public static int getRangedInt(Scanner console, String prompt, int low, int high) {
        while (true) {
            System.out.print(prompt + " [" + low + "-" + high + "]: ");
            String input = console.nextLine().trim();
            try {
                int number = Integer.parseInt(input);
                if (number >= low && number <= high) {
                    return number;
                }
            } catch (NumberFormatException invalidNumber) {
                // Use the same prompt again for text and out-of-range numbers.
            }
            System.out.println("Enter a whole number from " + low + " to " + high + ".");
        }
    }

    public static boolean getYNConfirm(Scanner console, String prompt) {
        while (true) {
            System.out.print(prompt + " [Y/N]: ");
            String input = console.nextLine().trim();
            if (input.equalsIgnoreCase("Y")) {
                return true;
            }
            if (input.equalsIgnoreCase("N")) {
                return false;
            }
            System.out.println("Enter Y or N.");
        }
    }
}
