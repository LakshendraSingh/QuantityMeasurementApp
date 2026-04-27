public enum WeightUnit {
    KILOGRAM(1.0),
    GRAM(0.001),
    POUND(0.453592);

    private final double conversionFactorToKg;

    WeightUnit(double factor) {
        this.conversionFactorToKg = factor;
    }

    public double toBaseUnit(double value) {
        return value * conversionFactorToKg;
    }

    public double fromBaseUnit(double baseValue) {
        return baseValue / conversionFactorToKg;
    }
}