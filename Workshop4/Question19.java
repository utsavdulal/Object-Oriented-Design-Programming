package workshop4;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Question19 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int age = 0;
        boolean ok = false;

        while (!ok) {
            try {
                System.out.print("Enter your age: ");
                age = sc.nextInt();
                ok = true;
            } catch (InputMismatchException e) {
                System.out.println("That is not a number, try again");
                sc.next();   // remove the wrong input
            }
        }

        System.out.println("Your age is " + age);
    }
}
