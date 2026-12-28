package workshop4;

import java.io.FileReader;
import java.io.IOException;

public class Question3 {

    /*
     Exception Hierarchy

     Object
       |
     Throwable
       |-- Error                         (serious problems, not handled usually)
       |     |-- StackOverflowError
       |     |-- OutOfMemoryError
       |
       |-- Exception                     (problems we can handle)
             |-- IOException             (checked)
             |     |-- FileNotFoundException
             |-- RuntimeException        (unchecked)
                   |-- ArithmeticException
                   |-- NullPointerException
                   |-- IndexOutOfBoundsException
                         |-- ArrayIndexOutOfBoundsException
    */

    static void loop() {
        loop();
    }

    public static void main(String[] args) {

        try {
            loop();
        } catch (StackOverflowError e) {
            System.out.println("Error -> StackOverflowError");
        }

        try {
            FileReader f = new FileReader("abc.txt");
        } catch (IOException e) {
            System.out.println("Exception -> IOException (FileNotFoundException)");
        }

        try {
            int x = 5 / 0;
        } catch (ArithmeticException e) {
            System.out.println("RuntimeException -> ArithmeticException");
        }

        try {
            String s = null;
            s.length();
        } catch (NullPointerException e) {
            System.out.println("RuntimeException -> NullPointerException");
        }

        try {
            int[] arr = new int[3];
            arr[5] = 1;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("RuntimeException -> ArrayIndexOutOfBoundsException");
        }
    }
}
