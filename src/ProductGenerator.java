import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Scanner;

/** Collects Product records and writes them to products.csv using toCSV(). */
public class ProductGenerator {
    private static final Path OUTPUT = Path.of("products.csv");

    public static void main(String[] args) {
        ArrayList<Product> products = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        SafeInput si = new SafeInput(scanner);

        System.out.println("=== Product Generator ===");

        boolean again;
        do {
            String name = si.getNonZeroLenString("Name");
            String description = si.getNonZeroLenString("Description"); // change to manual read if you want to allow blank
            String id = si.getNonZeroLenString("Product ID (non-blank)");
            double cost = getNonNegativeDouble(scanner, "Cost (>= 0)");

            Product p = new Product(name, description, id, cost);
            products.add(p);
            System.out.println("Added: " + p.getName() + "  ($" + String.format(java.util.Locale.US, "%.2f", p.getCost()) + ")");

            again = si.getYNConfirm("Add another product?");
        } while (again);

        try (BufferedWriter bw = Files.newBufferedWriter(OUTPUT)) {
            bw.write("name,description,id,cost");
            bw.newLine();
            for (Product p : products) {
                bw.write(p.toCSV());
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error writing " + OUTPUT + ": " + e.getMessage());
            return;
        }

        System.out.println("Wrote " + products.size() + " record(s) to " + OUTPUT.toAbsolutePath());
    }

    /** Simple helper for a non-negative double without modifying SafeInput. */
    private static double getNonNegativeDouble(Scanner in, String prompt) {
        while (true) {
            System.out.print(prompt + ": ");
            String s = in.nextLine().trim();
            try {
                double d = Double.parseDouble(s);
                if (d >= 0) return d;
                System.out.println("Value must be >= 0.");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number (e.g., 19.99).");
            }
        }
    }
}

