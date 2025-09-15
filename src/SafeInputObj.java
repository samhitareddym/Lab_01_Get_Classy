import java.util.Scanner;

/**
 * Instance-based version of the CP I SafeInput library.
 * A single Scanner named 'pipe' is kept as a field. All methods use it.
 */
public class SafeInputObj {
    /** Scanner used by all methods. */
    private final Scanner pipe;

    /** Default: uses System.in */
    public SafeInputObj() {
        this.pipe = new Scanner(System.in);
    }

    /** Inject a Scanner (useful for testing with canned input). */
    public SafeInputObj(Scanner scanner) {
        this.pipe = scanner;
    }

    /** Prompt until non-blank text is entered; returns trimmed text. */
    public String getNonZeroLenString(String prompt) {
        while (true) {
            System.out.print(prompt + ": ");
            String s = pipe.nextLine().trim();
            if (!s.isBlank()) return s;
            System.out.println("Input may not be blank. Try again.");
        }
    }

    /** Prompt until the input matches the regex pattern; returns the raw input. */
    public String getRegExString(String prompt, String pattern) {
        while (true) {
            System.out.print(prompt + ": ");
            String s = pipe.nextLine().trim();
            if (s.matches(pattern)) return s;
            System.out.println("Must match pattern: " + pattern);
        }
    }

    /** Prompt until an int is entered. */
    public int getInt(String prompt) {
        while (true) {
            System.out.print(prompt + ": ");
            String s = pipe.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    /** Prompt until a double is entered. */
    public double getDouble(String prompt) {
        while (true) {
            System.out.print(prompt + ": ");
            String s = pipe.nextLine().trim();
            try {
                return Double.parseDouble(s);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number (e.g., 19.99).");
            }
        }
    }

    /** Prompt until an int in [low, high] inclusive is entered. */
    public int getRangedInt(String prompt, int low, int high) {
        while (true) {
            System.out.print(prompt + " [" + low + "-" + high + "]: ");
            String s = pipe.nextLine().trim();
            try {
                int n = Integer.parseInt(s);
                if (n >= low && n <= high) return n;
                System.out.println("Value must be between " + low + " and " + high + ".");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    /** Prompt until a double in [low, high] inclusive is entered. */
    public double getRangedDouble(String prompt, double low, double high) {
        while (true) {
            System.out.print(prompt + " [" + low + "-" + high + "]: ");
            String s = pipe.nextLine().trim();
            try {
                double d = Double.parseDouble(s);
                if (d >= low && d <= high) return d;
                System.out.println("Value must be between " + low + " and " + high + ".");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number (e.g., 3.14).");
            }
        }
    }

    /** Yes/No confirmation. Accepts y/yes or n/no (case-insensitive). */
    public boolean getYNConfirm(String prompt) {
        while (true) {
            System.out.print(prompt + " [y/n]: ");
            String s = pipe.nextLine().trim().toLowerCase();
            if (s.equals("y") || s.equals("yes")) return true;
            if (s.equals("n") || s.equals("no")) return false;
            System.out.println("Please enter y or n.");
        }
    }
}

