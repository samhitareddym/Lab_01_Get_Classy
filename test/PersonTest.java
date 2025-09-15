
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Calendar;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit tests for Person.
 * Per spec: test constructors, all mutator/setter methods, and specified methods.
 * (Do NOT need to test getters.)
 */
public class PersonTest {

    private Person p;

    @BeforeEach
    void setUp() {
        p = new Person("Ada", "Lovelace", "12345", "Dr.", 2000);
    }

    @Test
    void testConstructorValid() {
        assertEquals("Ada", p.getFirstName());
        assertEquals("Lovelace", p.getLastName());
        assertEquals("12345", p.getId());
        assertEquals("Dr.", p.getTitle());
        assertEquals(2000, p.getYob());
    }

    @Test
    void testConstructorRejectsBadId() {
        assertThrows(IllegalArgumentException.class, () ->
                new Person("A", "B", "12A45", "Ms.", 1990));
    }

    @Test
    void testConstructorRejectsBadYob() {
        assertThrows(IllegalArgumentException.class, () ->
                new Person("A", "B", "999", "Ms.", 1939));
        assertThrows(IllegalArgumentException.class, () ->
                new Person("A", "B", "999", "Ms.", 2011));
    }

    @Test
    void testSetters() {
        p.setFirstName("Grace");
        p.setLastName("Hopper");
        p.setTitle("Prof.");
        p.setYob(1999);

        assertEquals("Grace", p.getFirstName());
        assertEquals("Hopper", p.getLastName());
        assertEquals("Prof.", p.getTitle());
        assertEquals(1999, p.getYob());
    }

    @Test
    void testSetYobRangeEnforced() {
        assertThrows(IllegalArgumentException.class, () -> p.setYob(1930));
        assertThrows(IllegalArgumentException.class, () -> p.setYob(2020));
    }

    @Test
    void testFullNameAndFormalName() {
        assertEquals("Ada Lovelace", p.fullName());
        assertEquals("Dr. Ada Lovelace", p.formalName());

        // Empty title falls back to full name
        Person q = new Person("Alan", "Turing", "7", "", 2001);
        assertEquals("Alan Turing", q.formalName());
    }

    @Test
    void testGetAgeCurrentYear() {
        int currentYear = Calendar.getInstance().get(Calendar.YEAR);
        int expected = Math.max(0, currentYear - p.getYob());
        assertEquals(String.valueOf(expected), p.getAge());
    }

    @Test
    void testGetAgeSpecificYear() {
        assertEquals("25", p.getAge(2025)); // 2025 - 2000
        assertEquals("0", p.getAge(1999));  // negative -> 0
    }

    @Test
    void testEqualityById() {
        Person sameId = new Person("X", "Y", "12345", "Mr.", 1970);
        Person diffId = new Person("Ada", "Lovelace", "54321", "Dr.", 2000);

        assertEquals(p, sameId);
        assertNotEquals(p, diffId);
        assertEquals(p.hashCode(), sameId.hashCode());
    }

    @Test
    void testToCSV_JSON_XML() {
        Person a = new Person("First", "Last", "999", "Ms.", 1980);
        assertEquals("First,Last,999,Ms.,1980", a.toCSV());

        String json = a.toJSON();
        assertTrue(json.contains("\"firstName\":\"First\""));
        assertTrue(json.contains("\"yob\":1980"));

        String xml = a.toXML();
        assertTrue(xml.contains("<Person>"));
        assertTrue(xml.contains("<yob>1980</yob>"));
    }

    @Test
    void testToStringNotEmpty() {
        assertFalse(p.toString().isBlank());
    }
}

