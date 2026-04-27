@Test
void testConversion_CentimeterToInch() {
    double result = QuantityMeasurementApp.QuantityLength.convert(
            2.54,
            QuantityMeasurementApp.LengthUnit.CENTIMETER,
            QuantityMeasurementApp.LengthUnit.INCH
    );

    assertEquals(1.0, result, 1e-6); // epsilon comparison
}