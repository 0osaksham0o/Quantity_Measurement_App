package UC2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class Uc2_test {

    @Test
    void givenSameFeetValues_shouldReturnTrue() {
        assertTrue(Uc2.areEqualInFeet(5.0, 5.0));
    }

    @Test
    void givenDifferentFeetValues_shouldReturnFalse() {
        assertFalse(Uc2.areEqualInFeet(5.0, 6.0));
    }

    @Test
    void givenSameInchesValues_shouldReturnTrue() {
        assertTrue(Uc2.areEqualInInches(24.0, 24.0));
    }

    @Test
    void givenDifferentInchesValues_shouldReturnFalse() {
        assertFalse(Uc2.areEqualInInches(24.0, 36.0));
    }

    @Test
    void givenFeetAndInchesEqual_shouldReturnTrue() {
        assertTrue(Uc2.feetAndInchesEqual(2.0, 24.0));
    }

    @Test
    void givenFeetAndInchesNotEqual_shouldReturnFalse() {
        assertFalse(Uc2.feetAndInchesEqual(2.0, 25.0));
    }
}