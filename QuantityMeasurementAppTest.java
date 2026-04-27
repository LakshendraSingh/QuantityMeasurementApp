import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class QuantityMeasurementTest {

    @Test
    void testLengthAddition() {
        QuantityLength l1 = new QuantityLength(1, LengthUnit.FEET);
        QuantityLength l2 = new QuantityLength(12, LengthUnit.INCHES);

        assertEquals(new QuantityLength(2, LengthUnit.FEET), l1.add(l2));
    }

    @Test
    void testLengthConversion() {
        QuantityLength l = new QuantityLength(1, LengthUnit.FEET);
        assertEquals(new QuantityLength(12, LengthUnit.INCHES), l.convertTo(LengthUnit.INCHES));
    }

    @Test
    void testWeightEquality() {
        QuantityWeight w1 = new QuantityWeight(1, WeightUnit.KILOGRAM);
        QuantityWeight w2 = new QuantityWeight(1000, WeightUnit.GRAM);

        assertEquals(w1, w2);
    }

    @Test
    void testWeightAddition() {
        QuantityWeight w1 = new QuantityWeight(1, WeightUnit.KILOGRAM);
        QuantityWeight w2 = new QuantityWeight(1000, WeightUnit.GRAM);

        assertEquals(new QuantityWeight(2, WeightUnit.KILOGRAM), w1.add(w2));
    }

    @Test
    void testCrossCategoryComparison() {
        QuantityLength l = new QuantityLength(1, LengthUnit.FEET);
        QuantityWeight w = new QuantityWeight(1, WeightUnit.KILOGRAM);

        assertNotEquals(l, w);
    }
}