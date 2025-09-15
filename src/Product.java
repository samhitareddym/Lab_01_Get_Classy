import java.util.Objects;
import java.util.Locale;

/**
 * Product record with immutable id.
 * Fields: name, description, id (never changes), cost (>= 0).
 * Includes constructors, getters, allowed setters (no id setter),
 * toString, equals/hashCode (by id), and toCSV()/toJSON()/toXML().
 */
public class Product {
    private String name;
    private String description;   // may be blank
    private final String id;      // immutable after construction
    private double cost;          // must be >= 0

    public static final double MIN_COST = 0.0;

    /** Full-args constructor. */
    public Product(String name, String description, String id, double cost) {
        setName(requireNonBlank(name, "name"));
        setDescription(description); // allow blank
        this.id = validateId(id);
        setCost(cost);
    }

    /** Convenience constructor without description (sets to empty). */
    public Product(String name, String id, double cost) {
        this(name, "", id, cost);
    }

    /** Copy constructor. */
    public Product(Product other) {
        this(other.name, other.description, other.id, other.cost);
    }

    // ===== Getters =====
    public String getName()        { return name; }
    public String getDescription() { return description; }
    public String getId()          { return id; }
    public String getID()          { return getId(); } // alias if needed
    public double getCost()        { return cost; }

    // ===== Setters (no setter for id) =====
    public void setName(String name) {
        this.name = requireNonBlank(name, "name");
    }

    /** Allow blank; normalize null -> "" and trim. */
    public void setDescription(String description) {
        this.description = (description == null) ? "" : description.trim();
    }

    /** Cost must be >= 0. */
    public void setCost(double cost) {
        if (cost < MIN_COST) {
            throw new IllegalArgumentException("cost must be >= " + MIN_COST);
        }
        this.cost = cost;
    }

    // ===== Serialization helpers =====
    /** CSV: name,description,id,cost (cost formatted to 2 decimals, US locale). */
    public String toCSV() {
        return String.join(",",
                csvEscape(name),
                csvEscape(description),
                csvEscape(id),
                String.format(Locale.US, "%.2f", cost));
    }

    /** JSON object string. */
    public String toJSON() {
        return "{"
                + "\"name\":\"" + jsonEscape(name) + "\","
                + "\"description\":\"" + jsonEscape(description) + "\","
                + "\"id\":\"" + jsonEscape(id) + "\","
                + "\"cost\":" + String.format(Locale.US, "%.2f", cost)
                + "}";
    }

    /** XML string. */
    public String toXML() {
        return "<Product>"
                + "<name>" + xmlEscape(name) + "</name>"
                + "<description>" + xmlEscape(description) + "</description>"
                + "<id>" + xmlEscape(id) + "</id>"
                + "<cost>" + String.format(Locale.US, "%.2f", cost) + "</cost>"
                + "</Product>";
    }

    // ===== Overrides =====
    @Override public String toString() {
        return "Product{name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", id='" + id + '\'' +
                ", cost=" + String.format(Locale.US, "%.2f", cost) +
                '}';
    }

    /** Data-class equality by immutable id. */
    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Product p)) return false;
        return id.equals(p.id);
    }

    @Override public int hashCode() {
        return Objects.hash(id);
    }

    // ===== Helpers =====
    private static String requireNonBlank(String s, String field) {
        if (s == null || s.isBlank()) throw new IllegalArgumentException(field + " must be non-empty");
        return s.trim();
    }
    /** For Product, any non-blank id is fine (spec doesn't force digits). */
    private static String validateId(String id) {
        return requireNonBlank(id, "id");
    }
    private static String csvEscape(String s) { return s == null ? "" : s.trim(); } // assume no commas per lab
    private static String jsonEscape(String s) {
        if (s == null) return "";
        return s.replace("\\","\\\\").replace("\"","\\\"");
    }
    private static String xmlEscape(String s) {
        if (s == null) return "";
        return s.replace("&","&amp;").replace("<","&lt;").replace(">","&gt;")
                .replace("\"","&quot;").replace("'","&apos;");
    }
}

