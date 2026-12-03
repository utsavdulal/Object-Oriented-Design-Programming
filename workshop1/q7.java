package workshop1;

import java.util.Scanner;

public class q7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter principal amount: ");
        int principal = sc.nextInt();

        System.out.println("Enter rate of interest: ");
        double rate = sc.nextDouble();

        System.out.println("Enter time: ");
        double time = sc.nextDouble();

        // Calculate Simple Interest: (P * R * T) / 100
        double simpleInterest = (principal * rate * time) / 100.0;

        System.out.println("Simple Interest: " + simpleInterest);

        sc.close();
    }
}
