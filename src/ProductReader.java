import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

/** Reads products.csv into ArrayList<Product> and prints a table. */
public class ProductReader {
    private static final Path INPUT = Path.of("products.csv");

    public static void main(String[] args) {
        ArrayList<Product> products = new ArrayList<>();

        if (!Files.exists(INPUT)) {
            System.err.println("File not found: " + INPUT.toAbsolutePath());
            System.err.println("Run ProductGenerator first.");
            return;
        }

        try (BufferedReader br = Files.newBufferedReader(INPUT)) {
            String line;
            boolean first = true;
            while ((line = br.readLine()) != null) {
                if (line.isBlank()) continue;
                if (first && line.toLowerCase().startsWith("name,")) { first = false; continue; }
                first = false;

                String[] parts = line.split(",", -1);
                if (parts.length != 4) { System.err.println("Skip malformed: " + line); continue; }

                String name = parts[0].trim();
                String description = parts[1].trim();
                String id = parts[2].trim();
                double cost;
                try { cost = Double.parseDouble(parts[3].trim()); }
                catch (NumberFormatException e) { System.err.println("Bad cost: " + line); continue; }

                try {
                    products.add(new Product(name, description, id, cost));
                } catch (IllegalArgumentException ex) {
                    System.err.println("Invalid record skipped: " + ex.getMessage());
                }
            }
        } catch (IOException e) {
            System.err.println("Read error: " + e.getMessage());
            return;
        }

        System.out.println("=== Products Table (" + products.size() + " record(s)) ===");
        System.out.printf("%-18s %-24s %-12s %-8s%n", "Name", "Description", "ID", "Cost");
        System.out.println("-----------------------------------------------------------------------");
        for (Product p : products) {
            System.out.printf("%-18s %-24s %-12s $%-8.2f%n",
                    p.getName(), p.getDescription(), p.getId(), p.getCost());
        }
    }
}

