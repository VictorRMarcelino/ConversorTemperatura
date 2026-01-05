package com.backend;

public enum EnumConversion {

    CELSIUS_TO_FAHRENHEIT(1, "Celsius to Fahrenheit"),
    FAHRENHEIT_TO_CELSIUS(2, "Fahrenheit to Celsius"),
    CELSIUS_TO_KELVIN(3, "Celsius to Kelvin"),
    KELVIN_TO_CELSIUS(4, "Kelvin to Celsius"),
    FAHRENHEIT_TO_KELVIN(5, "Fahrenheit to Kelvin"),
    KELVIN_TO_FAHRENHEIT(6, "Kelvin to Fahrenheit");

    int conversionValue;
    String conversionDescription;

    EnumConversion(int valor, String description) {
        conversionValue = valor;
        conversionDescription = description;
    }

    public static EnumConversion fromInt(int value) {
        for (EnumConversion e : EnumConversion.values()) {
            if (e.conversionValue == value) {
                return e;
            }
        }
        return null;
    }
}