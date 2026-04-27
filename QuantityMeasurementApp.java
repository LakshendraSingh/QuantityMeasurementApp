public class QuantityMeasurementApp {

    public static void main(String[] args) {

        QuantityLength a = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength b = new QuantityLength(12.0, LengthUnit.INCHES);

        // Equality
        System.out.println(a.equals(b)); // true

        // Conversion
        System.out.println(a.convertTo(LengthUnit.INCHES)); // 12 inches

        // Static conversion
        System.out.println(QuantityLength.convert(3.0, LengthUnit.YARDS, LengthUnit.FEET)); // 9

        // Addition (default)
        System.out.println(a.add(b)); // 2 feet

        // Addition with target unit
        System.out.println(a.add(b, LengthUnit.INCHES)); // 24 inches
        System.out.println(a.add(b, LengthUnit.YARDS));  // ~0.667 yards
    }
}