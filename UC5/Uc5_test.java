package UC5;



import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Uc5_test {

    @Test
    public void testFeetEquality() {
        Length length1 = new Length(5.0, Length.LengthUnit.FEET);
        Length length2 = new Length(5.0, Length.LengthUnit.FEET);
        assertTrue(Uc5.demonstrateLengthEquality(length1, length2));
    }

    @Test
    public void testInchesEquality() {
        Length length1 = new Length(12.0, Length.LengthUnit.INCHES);
        Length length2 = new Length(12.0, Length.LengthUnit.INCHES);
        assertTrue(Uc5.demonstrateLengthEquality(length1, length2));
    }

    @Test
    public void testFeetInchesComparison() {
        Length feet = new Length(1.0, Length.LengthUnit.FEET);
        Length inches = new Length(12.0, Length.LengthUnit.INCHES);
        assertTrue(Uc5.demonstrateLengthEquality(feet, inches));
    }

    @Test
    public void testFeetInequality() {
        Length length1 = new Length(5.0, Length.LengthUnit.FEET);
        Length length2 = new Length(6.0, Length.LengthUnit.FEET);
        assertFalse(Uc5.demonstrateLengthEquality(length1, length2));
    }

    @Test
    public void testInchesInequality() {
        Length length1 = new Length(10.0, Length.LengthUnit.INCHES);
        Length length2 = new Length(12.0, Length.LengthUnit.INCHES);
        assertFalse(Uc5.demonstrateLengthEquality(length1, length2));
    }

    @Test
    public void testCrossUnitInequality() {
        Length feet = new Length(1.0, Length.LengthUnit.FEET);
        Length inches = new Length(10.0, Length.LengthUnit.INCHES);
        assertFalse(Uc5.demonstrateLengthEquality(feet, inches));
    }

    @Test
    public void testMultipleFeetComparison() {
        Length feet = new Length(2.0, Length.LengthUnit.FEET);
        Length inches = new Length(24.0, Length.LengthUnit.INCHES);
        assertTrue(Uc5.demonstrateLengthEquality(feet, inches));
    }

    @Test
    public void yardEquals36Inches() {
        Length yard = new Length(1.0, Length.LengthUnit.YARDS);
        Length inches = new Length(36.0, Length.LengthUnit.INCHES);
        assertTrue(Uc5.demonstrateLengthEquality(yard, inches));
    }

    @Test
    public void centimeterEquals39Point3701Inches() {
        Length cm = new Length(1.0, Length.LengthUnit.CENTIMETERS);
        Length inches = new Length(0.393701, Length.LengthUnit.INCHES);
        assertTrue(Uc5.demonstrateLengthEquality(cm, inches));
    }

    @Test
    public void threeFeetEqualsOneYard() {
        Length yard = new Length(1.0, Length.LengthUnit.YARDS);
        Length feet = new Length(3.0, Length.LengthUnit.FEET);
        assertTrue(Uc5.demonstrateLengthEquality(yard, feet));
    }

    @Test
    public void thirtyPoint48CmEqualsOneFoot() {
        Length cm = new Length(30.48, Length.LengthUnit.CENTIMETERS);
        Length foot = new Length(1.0, Length.LengthUnit.FEET);
        assertTrue(Uc5.demonstrateLengthEquality(cm, foot));
    }

    @Test
    public void yardNotEqualToInches() {
        Length yard = new Length(1.0, Length.LengthUnit.YARDS);
        Length inches = new Length(12.0, Length.LengthUnit.INCHES);
        assertFalse(Uc5.demonstrateLengthEquality(yard, inches));
    }

    @Test
    public void referenceEqualitySameObject() {
        Length length = new Length(5.0, Length.LengthUnit.FEET);
        assertTrue(Uc5.demonstrateLengthEquality(length, length));
    }

    @Test
    public void equalsReturnsFalseForNull() {
        Length length = new Length(5.0, Length.LengthUnit.FEET);
        assertFalse(Uc5.demonstrateLengthEquality(length, null));
    }

    @Test
    public void reflexiveSymmetricAndTransitiveProperty() {

        Length yard = new Length(1.0, Length.LengthUnit.YARDS);
        Length feet = new Length(3.0, Length.LengthUnit.FEET);
        Length inches = new Length(36.0, Length.LengthUnit.INCHES);

        assertTrue(Uc5.demonstrateLengthEquality(yard, feet));
        assertTrue(Uc5.demonstrateLengthEquality(feet, inches));
        assertTrue(Uc5.demonstrateLengthEquality(yard, inches));
    }

    @Test
    public void differentValuesSameUnitNotEqual() {
        Length l1 = new Length(1.0, Length.LengthUnit.YARDS);
        Length l2 = new Length(2.0, Length.LengthUnit.YARDS);
        assertFalse(Uc5.demonstrateLengthEquality(l1, l2));
    }

    @Test
    public void crossUnitEqualityDemonstrateMethod() {
        Length cm = new Length(2.54, Length.LengthUnit.CENTIMETERS);
        Length inch = new Length(1.0, Length.LengthUnit.INCHES);
        assertTrue(Uc5.demonstrateLengthEquality(cm, inch));
    }

    @Test
    public void convertFeetToInches() {

        Length lengthInInches = Uc5.demonstrateLengthConversion(
                3.0,
                Length.LengthUnit.FEET,
                Length.LengthUnit.INCHES);

        Length expectedLength = new Length(36.0, Length.LengthUnit.INCHES);

        assertTrue(Uc5.demonstrateLengthEquality(lengthInInches, expectedLength));
    }

    @Test
    public void convertYardsToInchesUsingOverloadedMethod() {

        Length lengthInYards = new Length(2.0, Length.LengthUnit.YARDS);

        Length lengthInInches = Uc5.demonstrateLengthConversion(
                lengthInYards,
                Length.LengthUnit.INCHES);

        Length expectedLength = new Length(72.0, Length.LengthUnit.INCHES);

        assertTrue(Uc5.demonstrateLengthEquality(lengthInInches, expectedLength));
    }
}
