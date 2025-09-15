import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Builds an ArrayList<Person> from user input and writes all records to a CSV file.
 * Always use Person.toCSV() when persisting.
 */
public class PersonGenerator {
    private static final Path OUTPUT = Path.of("people.csv");

    public static void main(String[] args) {
        ArrayList<Person> people = new ArrayList<>();
        SafeInput si = new SafeInput(new Scanner(System.in));

        System.out.println("=== Person Generator ===");

        do {
            String first = si.getNonZeroLenString("First name");
            String last = si.getNonZeroLenString("Last name");
            String id = si.getRegExString("ID (digits only)", "\\d+");

            // You can restrict title set if your instructor wants; here just non-blank:
            String title = si.getNonZeroLenString("Title (Mr., Ms., Dr., Prof., etc.)");

            int yob = si.getRangedInt(
                    "Year of birth", Person.MIN_YOB, Person.MAX_YOB);

            Person p = new Person(first, last, id, title, yob);
            people.add(p);
            System.out.println("Added: " + p.formalName());

        } while (new SafeInput(new Scanner(System.in)).getYNConfirm("Add another person?")); // separate scanner avoids stale newline

        // Write CSV
        try (BufferedWriter bw = Files.newBufferedWriter(OUTPUT)) {
            bw.write("firstName,lastName,id,title,yob");
            bw.newLine();
            for (Person p : people) {
                bw.write(p.toCSV());
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error writing file: " + e.getMessage());
            return;
        }

        System.out.println("Wrote " + people.size() + " record(s) to " + OUTPUT.toAbsolutePath());
    }
}


