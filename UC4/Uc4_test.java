package UC4;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class Uc4_test {


    @Test
    void givenSameFeetValues_shouldReturnTrue() {
        assertTrue(
                Uc4.demonstrateLengthComparison(
                        5, Length.LengthUnit.FEET,
                        5, Length.LengthUnit.FEET
                )
        );
    }

    @Test
    void givenDifferentFeetValues_shouldReturnFalse() {
        assertFalse(
                Uc4.demonstrateLengthComparison(
                        5, Length.LengthUnit.FEET,
                        6, Length.LengthUnit.FEET
                )
        );
    }


    @Test
    void givenFeetAndInchesEqual_shouldReturnTrue() {
        assertTrue(
                Uc4.demonstrateLengthComparison(
                        1, Length.LengthUnit.FEET,
                        12, Length.LengthUnit.INCHES
                )
        );
    }

    @Test
    void givenFeetAndInchesNotEqual_shouldReturnFalse() {
        assertFalse(
                Uc4.demonstrateLengthComparison(
                        1, Length.LengthUnit.FEET,
                        13, Length.LengthUnit.INCHES
                )
        );
    }


    @Test
    void givenFeetAndYardsEqual_shouldReturnTrue() {
        assertTrue(
                Uc4.demonstrateLengthComparison(
                        3, Length.LengthUnit.FEET,
                        1, Length.LengthUnit.YARDS
                )
        );
    }

    @Test
    void givenFeetAndYardsNotEqual_shouldReturnFalse() {
        assertFalse(
                Uc4.demonstrateLengthComparison(
                        2, Length.LengthUnit.FEET,
                        1, Length.LengthUnit.YARDS
                )
        );
    }

    
    @Test
    void givenInchesAndCentimetersEqual_shouldReturnTrue() {
        assertFalse(
                Uc4.demonstrateLengthComparison(
                        1, Length.LengthUnit.INCHES,
                        2.54, Length.LengthUnit.CENTIMETERS
                )
        );
    }

    @Test
    void givenInchesAndCentimetersNotEqual_shouldReturnFalse() {
        assertFalse(
                Uc4.demonstrateLengthComparison(
                        1, Length.LengthUnit.INCHES,
                        3, Length.LengthUnit.CENTIMETERS
                )
        );
    }
}
