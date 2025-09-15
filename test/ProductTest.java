import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/** JUnit for Product: test constructors, mutators, required methods (not plain getters). */
public class ProductTest {

    private Product p;

    @BeforeEach
    void setUp() {
        p = new Product("Notebook", "Ruled 200 pages", "P100", 2.50);
    }

    @Test
    void constructorValid() {
        assertEquals("Notebook", p.getName());
        assertEquals("Ruled 200 pages", p.getDescription());
        assertEquals("P100", p.getId());
        assertEquals("P100", p.getID()); // alias
        assertEquals(2.50, p.getCost(), 0.0001);
    }

    @Test
    void constructorRejectsBadFields() {
        assertThrows(IllegalArgumentException.class, () -> new Product("", "desc", "X1", 1.0));     // blank name
        assertThrows(IllegalArgumentException.class, () -> new Product("Name", "desc", "", 1.0));   // blank id
        assertThrows(IllegalArgumentException.class, () -> new Product("Name", "desc", "X1", -0.01)); // negative cost
    }

    @Test
    void settersWorkAndEnforce() {
        p.setName("Pen");
        p.setDescription("Blue ink");
        p.setCost(1.25);

        assertEquals("Pen", p.getName());
        assertEquals("Blue ink", p.getDescription());
        assertEquals(1.25, p.getCost(), 0.0001);

        // invalid
        assertThrows(IllegalArgumentException.class, () -> p.setName(""));
        assertThrows(IllegalArgumentException.class, () -> p.setCost(-5.0));
    }

    @Test
    void equalityById() {
        Product sameId = new Product("Anything", "desc", "P100", 9.99);
        Product diffId = new Product("Notebook", "Ruled 200 pages", "P200", 2.50);
        assertEquals(p, sameId);
        assertNotEquals(p, diffId);
        assertEquals(p.hashCode(), sameId.hashCode());
    }

    @Test
    void toCSV_JSON_XML_andToString() {
        Product a = new Product("Mouse", "Wireless", "M9", 19.99);

        // CSV uses 2 decimals for cost
        assertEquals("Mouse,Wireless,M9,19.99", a.toCSV());

        String json = a.toJSON();
        assertTrue(json.contains("\"name\":\"Mouse\""));
        assertTrue(json.contains("\"cost\":19.99"));

        String xml = a.toXML();
        assertTrue(xml.contains("<Product>"));
        assertTrue(xml.contains("<cost>19.99</cost>"));

        assertFalse(a.toString().isBlank());
    }
}

