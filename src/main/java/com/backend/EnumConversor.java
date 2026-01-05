package com.backend;

enum EnumConversor {

    ABSOLUTE_ZERO(273.15),
    FAHRENHEIT_ZERO(32.0),
    FAHRENHEIT_PROPORTION(1.8);

    double value;

    EnumConversor(double value) {
        this.value = value;
    }
}
