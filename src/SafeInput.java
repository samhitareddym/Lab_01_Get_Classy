import java.util.Scanner;

/** Object-style SafeInput library for validated console input. */
public class SafeInput {
    private final Scanner in;

    public SafeInput(Scanner in) { this.in = in; }

    /** Non-blank string. */
    public String getNonZeroLenString(String prompt) {
        while (true) {
            System.out.print(prompt + ": ");
            String s = in.nextLine().trim();
            if (!s.isBlank()) return s;
            System.out.println("Input may not be blank. Try again.");
        }
    }

    /** Regex-matching string. */
    public String getRegExString(String prompt, String pattern) {
        while (true) {
            System.out.print(prompt + ": ");
            String s = in.nextLine().trim();
            if (s.matches(pattern)) return s;
            System.out.println("Must match pattern: " + pattern);
        }
    }

    /** Ranged int [low, high]. */
    public int getRangedInt(String prompt, int low, int high) {
        while (true) {
            System.out.print(prompt + " [" + low + "-" + high + "]: ");
            String s = in.nextLine().trim();
            try {
                int n = Integer.parseInt(s);
                if (n >= low && n <= high) return n;
                System.out.println("Value must be between " + low + " and " + high + ".");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    /** Yes/No confirm. */
    public boolean getYNConfirm(String prompt) {
        while (true) {
            System.out.print(prompt + " [y/n]: ");
            String s = in.nextLine().trim().toLowerCase();
            if (s.equals("y") || s.equals("yes")) return true;
            if (s.equals("n") || s.equals("no")) return false;
            System.out.println("Please enter y or n.");
        }
    }
}

