package workshop4;

import java.util.Scanner;

public class Question9 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        try {
            if (age < 0 || age > 120) {
                throw new IllegalArgumentException("Age is not valid");
            }
            System.out.println("Age accepted: " + age);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
