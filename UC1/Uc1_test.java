package UC1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Uc1_test {

    @Test
    void testSameObject() {
        Uc1.Feet f1 = new Uc1.Feet(5.0);
        assertTrue(f1.equals(f1));
    }

    @Test
    void testEqualValues() {
        Uc1.Feet f1 = new Uc1.Feet(5.0);
        Uc1.Feet f2 = new Uc1.Feet(5.0);
        assertTrue(f1.equals(f2));
    }

    @Test
    void testDifferentValues() {
        Uc1.Feet f1 = new Uc1.Feet(5.0);
        Uc1.Feet f2 = new Uc1.Feet(6.0);
        assertFalse(f1.equals(f2));
    }
}