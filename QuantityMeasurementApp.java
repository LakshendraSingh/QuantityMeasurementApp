public class QuantityMeasurementApp {

    public static void main(String[] args) {

        // Length examples
        QuantityLength l1 = new QuantityLength(1, LengthUnit.FEET);
        QuantityLength l2 = new QuantityLength(12, LengthUnit.INCHES);

        System.out.println(l1.add(l2)); // 2 FEET
        System.out.println(l1.add(l2, LengthUnit.YARDS)); // ~0.667 YARDS

        // Weight examples
        QuantityWeight w1 = new QuantityWeight(1, WeightUnit.KILOGRAM);
        QuantityWeight w2 = new QuantityWeight(1000, WeightUnit.GRAM);

        System.out.println(w1.equals(w2)); // true
        System.out.println(w1.add(w2)); // 2 KG
        System.out.println(w1.add(w2, WeightUnit.POUND)); // ~4.409 LB
    }
}