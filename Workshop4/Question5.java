package workshop4;

import java.io.FileReader;
import java.io.FileNotFoundException;

public class Question5 {

    public static void main(String[] args) {

        // Checked exception: compiler forces us to handle it
        try {
            FileReader fr = new FileReader("nofile.txt");
        } catch (FileNotFoundException e) {
            System.out.println("Checked exception: file not found");
        }

        // Unchecked exception: compiler does not force us
        try {
            int a = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Unchecked exception: divide by zero");
        }
    }
}
