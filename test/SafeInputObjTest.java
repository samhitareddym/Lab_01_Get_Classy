import org.junit.jupiter.api.Test;
import java.util.Scanner;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Passive tests by injecting a canned Scanner into SafeInputObj.
 * Each test feeds lines separated by '\n' so methods can retry until valid.
 */
public class SafeInputObjTest {

    @Test
    void testGetNonZeroLenString() {
        // first blank -> retry -> "Hello"
        Scanner sc = new Scanner("\n   \nHello\n");
        SafeInputObj si = new SafeInputObj(sc);
        assertEquals("Hello", si.getNonZeroLenString("Name"));
    }

    @Test
    void testGetRegExString() {
        // invalid "ABC" -> retry -> "1234567" matches \\d{7}
        Scanner sc = new Scanner("ABC\n1234567\n");
        SafeInputObj si = new SafeInputObj(sc);
        assertEquals("1234567", si.getRegExString("7-digit ID", "\\d{7}"));
    }

    @Test
    void testGetInt() {
        Scanner sc = new Scanner("x\n12\n");
        SafeInputObj si = new SafeInputObj(sc);
        assertEquals(12, si.getInt("Any int"));
    }

    @Test
    void testGetDouble() {
        Scanner sc = new Scanner("ponies\n3.14\n");
        SafeInputObj si = new SafeInputObj(sc);
        assertEquals(3.14, si.getDouble("Any double"), 1e-9);
    }

    @Test
    void testGetRangedInt() {
        // 200 (bad) -> 20 (good)
        Scanner sc = new Scanner("200\n20\n");
        SafeInputObj si = new SafeInputObj(sc);
        assertEquals(20, si.getRangedInt("Age", 1, 120));
    }

    @Test
    void testGetRangedDouble() {
        // -1 (bad) -> 2.5 (good)
        Scanner sc = new Scanner("-1\n2.5\n");
        SafeInputObj si = new SafeInputObj(sc);
        assertEquals(2.5, si.getRangedDouble("GPA", 0.0, 4.0), 1e-9);
    }

    @Test
    void testGetYNConfirmYesNoVariants() {
        Scanner yes = new Scanner("YeS\n");
        Scanner no  = new Scanner("n\n");
        assertTrue(new SafeInputObj(yes).getYNConfirm("Confirm?"));
        assertFalse(new SafeInputObj(no).getYNConfirm("Confirm?"));
    }
}
