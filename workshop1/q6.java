package workshop1;

import java.util.Scanner;

public class q6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter temperature in Celsius: ");
        double celsius = scanner.nextDouble();

        // Convert Celsius to Fahrenheit
        double fahrenheit = (celsius * 9.0 / 5.0) + 32;

        // Display result
        System.out.println("Temperature in Fahrenheit: " + fahrenheit);

        scanner.close();
    }
}

