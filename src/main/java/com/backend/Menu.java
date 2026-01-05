package com.backend;

import java.util.Scanner;

public class Menu {

    /** Init the loop of the menu */
    public void initLoop() {
        int option;
        int loop = 1;
        Scanner scanner = new Scanner(System.in);

        while (loop == 1) {
            System.out.println("=======================");
            System.out.println("What do you want to do?");
            System.out.println("1 - Convert");
            System.out.println("2 - History");
            System.out.println("3 - Exit");
            System.out.println("=======================");
            option = scanner.nextInt();

            switch (option) {
                case 1:
                    this.startConvertProcess();
                    break;
                case 2:
                    History history = new History();
                    String historyText = history.read();
                    System.out.println(historyText);
                    break;
                case 3:
                    loop = 0;
                    break;
                default:
                    break;
            }
        }
    }

    /** Start the process to convert a degree */
    public void startConvertProcess() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Which convert do you want to do?");

        for (EnumConversion conversion : EnumConversion.values()) {
            System.out.println(conversion.conversionValue + " - " + conversion.conversionDescription);
        }

        EnumConversion option = EnumConversion.fromInt(scanner.nextInt());
        System.out.println("Input the value you want to convert (Example: 70.5)");
        double degrees = scanner.nextInt();
        double degreesConverted = 0;
        StringBuilder result = new StringBuilder();
        result.append(degrees).append("° ");
        Conversor conversor = new Conversor();

        switch (option) {
            case EnumConversion.CELSIUS_TO_FAHRENHEIT:
                degreesConverted = conversor.celsiusToFahrenheit(degrees);
                result.append("Celsius to Fahrenheit");
                break;
            case EnumConversion.FAHRENHEIT_TO_CELSIUS:
                degreesConverted = conversor.fahrenheitToCelsius(degrees);
                result.append("Fahrenheit to Celsius");
                break;
            case EnumConversion.CELSIUS_TO_KELVIN:
                degreesConverted = conversor.celsiusToKelvin(degrees);
                result.append("Celsius to Kelvin");
                break;
            case EnumConversion.KELVIN_TO_CELSIUS:
                degreesConverted = conversor.kelvinToCelsius(degrees);
                result.append("Kelvin to Celsius");
                break;
            case EnumConversion.FAHRENHEIT_TO_KELVIN:
                degreesConverted = conversor.fahrenheitToKelvin(degrees);
                result.append("Fahrenheit to Kelvin");
                break;
            case EnumConversion.KELVIN_TO_FAHRENHEIT:
                degreesConverted = conversor.kelvinToFahrenheit(degrees);
                result.append("Kelvin to Fahrenheit");
                break;
            case null:
            default:
                System.out.println("A opção selecionada é inválida!");
                break;
        };

        result.append(" = ").append(degreesConverted).append('°');
        System.out.println(result);

        History history = new History();
        history.save(result.toString());
    }
}
