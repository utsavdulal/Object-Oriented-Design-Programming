package workshop4;

public class Question8 {

    public static void main(String[] args) {

        try {
            System.out.println("Outer try");

            try {
                System.out.println("Inner try");
                int a = 10 / 0;
            } catch (ArithmeticException e) {
                System.out.println("Inner catch: divide by zero");
            }

            int[] arr = new int[2];
            arr[3] = 5;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Outer catch: array index problem");
        }
    }
}
