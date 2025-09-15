import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

/** Reads people.csv into ArrayList<Person> and prints a table. */
public class PersonReader {
    private static final Path INPUT = Path.of("people.csv");

    public static void main(String[] args) {
        ArrayList<Person> people = new ArrayList<>();

        if (!Files.exists(INPUT)) {
            System.err.println("File not found: " + INPUT.toAbsolutePath());
            System.err.println("Run PersonGenerator first.");
            return;
        }

        try (BufferedReader br = Files.newBufferedReader(INPUT)) {
            String line;
            boolean first = true;
            while ((line = br.readLine()) != null) {
                if (line.isBlank()) continue;
                if (first && line.toLowerCase().startsWith("firstname,")) { first = false; continue; }
                first = false;

                String[] parts = line.split(",", -1);
                if (parts.length != 5) { System.err.println("Skip malformed: " + line); continue; }

                String firstName = parts[0].trim();
                String lastName  = parts[1].trim();
                String id        = parts[2].trim();
                String title     = parts[3].trim();
                int yob;
                try { yob = Integer.parseInt(parts[4].trim()); }
                catch (NumberFormatException e) { System.err.println("Bad YOB: " + line); continue; }

                try {
                    people.add(new Person(firstName, lastName, id, title, yob));
                } catch (IllegalArgumentException ex) {
                    System.err.println("Invalid record skipped: " + ex.getMessage());
                }
            }
        } catch (IOException e) {
            System.err.println("Read error: " + e.getMessage());
            return;
        }

        System.out.println("=== People Table (" + people.size() + " record(s)) ===");
        System.out.printf("%-12s %-12s %-10s %-8s %-4s %-4s%n",
                "FirstName", "LastName", "ID", "Title", "YOB", "Age");
        System.out.println("----------------------------------------------------------------");
        for (Person p : people) {
            System.out.printf("%-12s %-12s %-10s %-8s %-4d %-4s%n",
                    p.getFirstName(), p.getLastName(), p.getId(), p.getTitle(), p.getYob(), p.getAge());
        }
    }
}


