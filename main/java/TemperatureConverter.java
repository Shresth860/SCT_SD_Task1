import java.util.Scanner;

public class TemperatureConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Temperature Converter");
        System.out.println("1. Celsius");
        System.out.println("2. Fahrenheit");
        System.out.println("3. Kelvin");
        System.out.print("Enter the number of the input scale: ");
        int inputScale = sc.nextInt();

        System.out.print("Enter the temperature: ");
        double temp = sc.nextDouble();

        System.out.println("Choose output scale:");
        System.out.println("1. Celsius");
        System.out.println("2. Fahrenheit");
        System.out.println("3. Kelvin");
        System.out.print("Enter the number of the output scale: ");
        int outputScale = sc.nextInt();

        double result = 0;

        if (inputScale == outputScale) {
            result = temp; // No conversion needed
        } else {
            switch (inputScale) {
                case 1: // Celsius
                    if (outputScale == 2) result = celsiusToFahrenheit(temp);
                    else if (outputScale == 3) result = celsiusToKelvin(temp);
                    break;
                case 2: // Fahrenheit
                    if (outputScale == 1) result = fahrenheitToCelsius(temp);
                    else if (outputScale == 3) result = fahrenheitToKelvin(temp);
                    break;
                case 3: // Kelvin
                    if (outputScale == 1) result = kelvinToCelsius(temp);
                    else if (outputScale == 2) result = kelvinToFahrenheit(temp);
                    break;
                default:
                    System.out.println("Invalid input scale");
                    System.exit(0);
            }
        }

        System.out.printf("Converted temperature: %.2f\n", result);

    }
    public static double celsiusToFahrenheit(double c) {
        return (c * 9 / 5) + 32;
    }

    // Convert Celsius to Kelvin
    public static double celsiusToKelvin(double c) {
        return c + 273.15;
    }

    // Convert Fahrenheit to Celsius
    public static double fahrenheitToCelsius(double f) {
        return (f - 32) * 5 / 9;
    }

    // Convert Fahrenheit to Kelvin
    public static double fahrenheitToKelvin(double f) {
        return (f - 32) * 5 / 9 + 273.15;
    }

    // Convert Kelvin to Celsius
    public static double kelvinToCelsius(double k) {
        return k - 273.15;
    }

    // Convert Kelvin to Fahrenheit
    public static double kelvinToFahrenheit(double k) {
        return (k - 273.15) * 9 / 5 + 32;
    }

}
