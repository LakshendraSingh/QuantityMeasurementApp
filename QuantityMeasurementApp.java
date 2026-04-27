public class QuantityMeasurementApp {

    public static void main(String[] args) {

        QuantityLength a = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength b = new QuantityLength(12.0, LengthUnit.INCHES);

        // Equality
        System.out.println("Equal: " + a.equals(b));

        // Conversion
        double inches = QuantityLength.convert(1.0, LengthUnit.FEET, LengthUnit.INCHES);
        System.out.println("1 foot in inches: " + inches);

        // Addition (UC6)
        System.out.println("Add (default): " + a.add(b));

        // Addition with target unit (UC7)
        System.out.println("Add in YARDS: " + a.add(b, LengthUnit.YARDS));
        System.out.println("Add in INCHES: " + a.add(b, LengthUnit.INCHES));
    }
}