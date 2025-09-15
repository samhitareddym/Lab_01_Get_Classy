import java.util.Calendar;
import java.util.Objects;

/**
 * Person data record: firstName, lastName, id (digits, immutable), title, yob (1940–2010).
 * Includes constructors, getters, allowed setters (no setter for id), toString, equals/hashCode (by id),
 * fullName/formalName, getAge(), getAge(int), and toCSV()/toJSON()/toXML().
 */
public class Person {
    private String firstName;
    private String lastName;
    private final String id;   // immutable after construction
    private String title;      // may be blank
    private int yob;           // 1940 - 2010

    public static final int MIN_YOB = 1940;
    public static final int MAX_YOB = 2010;

    /** Full-args constructor with validation (title may be blank). */
    public Person(String firstName, String lastName, String id, String title, int yob) {
        setFirstName(requireNonBlank(firstName, "firstName"));
        setLastName(requireNonBlank(lastName, "lastName"));
        this.id = validateId(id);
        setTitle(title);          // allow blank
        setYob(yob);
    }

    /** Convenience constructor without title (sets to empty). */
    public Person(String firstName, String lastName, String id, int yob) {
        this(firstName, lastName, id, "", yob);
    }

    /** Copy constructor. */
    public Person(Person other) {
        this(other.firstName, other.lastName, other.id, other.title, other.yob);
    }

    // ===== Getters =====
    public String getFirstName() { return firstName; }
    public String getLastName()  { return lastName; }
    public String getId()        { return id; }
    public String getTitle()     { return title; }
    public int getYob()          { return yob; }
    // Back-compat aliases some tests/instructors use:
    public String getID()        { return getId(); }
    public int getYOB()          { return getYob(); }

    // ===== Setters (no setter for id) =====
    public void setFirstName(String firstName) { this.firstName = requireNonBlank(firstName, "firstName"); }
    public void setLastName(String lastName)   { this.lastName = requireNonBlank(lastName, "lastName"); }

    /** Allow blank; normalize null -> "" and trim whitespace. */
    public void setTitle(String title) {
        this.title = (title == null) ? "" : title.trim();
    }

    /** YOB must be within [MIN_YOB, MAX_YOB]. */
    public void setYob(int yob) {
        if (yob < MIN_YOB || yob > MAX_YOB) {
            throw new IllegalArgumentException("YOB must be between " + MIN_YOB + " and " + MAX_YOB);
        }
        this.yob = yob;
    }

    // ===== Required methods =====
    /** @return "first last" */
    public String fullName() {
        return firstName + " " + lastName;
    }

    /** @return "title first last" or just fullName() if title blank */
    public String formalName() {
        return (title == null || title.isBlank()) ? fullName() : title + " " + fullName();
    }

    /** @return age this year (as String) using Calendar */
    public String getAge() {
        int currentYear = Calendar.getInstance().get(Calendar.YEAR);
        return String.valueOf(Math.max(0, currentYear - yob));
    }

    /** @return age vs a specific year (as String) */
    public String getAge(int year) {
        return String.valueOf(Math.max(0, year - yob));
    }

    /** @return CSV: firstName,lastName,id,title,yob */
    public String toCSV() {
        return String.join(",", csvEscape(firstName), csvEscape(lastName),
                csvEscape(id), csvEscape(title), String.valueOf(yob));
    }

    /** @return JSON object string */
    public String toJSON() {
        return "{"
                + "\"firstName\":\"" + jsonEscape(firstName) + "\","
                + "\"lastName\":\"" + jsonEscape(lastName) + "\","
                + "\"id\":\"" + jsonEscape(id) + "\","
                + "\"title\":\"" + jsonEscape(title) + "\","
                + "\"yob\":" + yob
                + "}";
    }

    /** @return XML string */
    public String toXML() {
        return "<Person>"
                + "<firstName>" + xmlEscape(firstName) + "</firstName>"
                + "<lastName>" + xmlEscape(lastName) + "</lastName>"
                + "<id>" + xmlEscape(id) + "</id>"
                + "<title>" + xmlEscape(title) + "</title>"
                + "<yob>" + yob + "</yob>"
                + "</Person>";
    }

    // ===== Overrides =====
    @Override public String toString() {
        return "Person{firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", id='" + id + '\'' +
                ", title='" + title + '\'' +
                ", yob=" + yob + '}';
    }

    /** Equality by immutable id. */
    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Person p)) return false;
        return id.equals(p.id);
    }
    @Override public int hashCode() { return Objects.hash(id); }

    // ===== Helpers =====
    private static String requireNonBlank(String s, String field) {
        if (s == null || s.isBlank()) throw new IllegalArgumentException(field + " must be non-empty");
        return s;
    }
    private static String validateId(String id) {
        requireNonBlank(id, "id");
        if (!id.matches("\\d+")) throw new IllegalArgumentException("id must be digits only");
        return id;
    }
    private static String csvEscape(String s) { return s == null ? "" : s.trim(); }
    private static String jsonEscape(String s) {
        if (s == null) return "";
        return s.replace("\\", "\\\\").replace("\"", "\\\"");
    }
    private static String xmlEscape(String s) {
        if (s == null) return "";
        return s.replace("&","&amp;").replace("<","&lt;").replace(">","&gt;")
                .replace("\"","&quot;").replace("'","&apos;");
    }
}



