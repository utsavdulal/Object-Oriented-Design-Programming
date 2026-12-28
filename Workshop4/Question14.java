package workshop4;

public class Question14 {

    public static void main(String[] args) {

        try {
            int[] arr = new int[3];
            arr[4] = 10;
            int a = 10 / 0;
        } catch (ArithmeticException | ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught: " + e);
        }
    }
}
