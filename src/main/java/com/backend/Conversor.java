package com.backend;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Conversor {

    /**
     * Convert the degrees in Celsius to Fahrenheit
     * @param degrees The degrees in Celsius
     * @return Return the result of the conversion from Celsius to Fahrenheit
     */
    public double celsiusToFahrenheit(double degrees) {
        return this.adjustDecimalFormat((degrees * EnumConversor.FAHRENHEIT_PROPORTION.value) + EnumConversor.FAHRENHEIT_ZERO.value);
    }

    /**
     * Convert the degrees in Celsius to Kelvin
     * @param degrees The degrees in Celsius
     * @return Return the result of the conversion from Celsius to Kelvin
     */
    public double celsiusToKelvin(double degrees) {
        return this.adjustDecimalFormat(degrees + EnumConversor.ABSOLUTE_ZERO.value);
    }

    /**
     * Convert the degrees in Fahrenheit to Celsius
     * @param degrees The degrees in Celsius
     * @return Return the result of the conversion from Fahrenheit to Celsius
     */
    public double fahrenheitToCelsius(double degrees) {
        return this.adjustDecimalFormat((degrees - EnumConversor.FAHRENHEIT_ZERO.value) / EnumConversor.FAHRENHEIT_PROPORTION.value);
    }

    /**
     * Convert the degrees in Fahrenheit to Kelvin
     * @param degrees The degrees in Celsius
     * @return Return the result of the conversion from Fahrenheit to Kelvin
     */
    public double fahrenheitToKelvin(double degrees) {
        return this.adjustDecimalFormat(((degrees - EnumConversor.FAHRENHEIT_ZERO.value) * EnumConversor.FAHRENHEIT_PROPORTION.value) + EnumConversor.ABSOLUTE_ZERO.value);
    }

    /**
     * Convert the degrees in Kelvin to Celsius
     * @param degrees The degrees in Celsius
     * @return Return the result of the conversion from Kelvin to Celsius
     */
    public double kelvinToCelsius(double degrees) {
        return this.adjustDecimalFormat(degrees - EnumConversor.ABSOLUTE_ZERO.value);
    }

    /**
     * Convert the degrees in Kelvin to Fahrenheit
     * @param degrees The degrees in Celsius
     * @return Return the result of the conversion from Kelvin to Fahrenheit
     */
    public double kelvinToFahrenheit(double degrees) {
        return this.adjustDecimalFormat(((degrees - EnumConversor.ABSOLUTE_ZERO.value) * EnumConversor.FAHRENHEIT_PROPORTION.value) + EnumConversor.FAHRENHEIT_ZERO.value);
    }

    /**
     * Adjust the decimal format from the degrees
     * @param degrees degrees returned from the calc
     * @return degrees with the decimal format adjusted
     */
    private double adjustDecimalFormat(double degrees) {
        BigDecimal bigDecimal = new BigDecimal(degrees);
        return bigDecimal.setScale(2, RoundingMode.HALF_UP).doubleValue();
    }
}
