package workshop4;

public class Question11 {

    public static void main(String[] args) {

        try {
            int a = 10 / 0;
            System.out.println("This line will not run");
        } catch (ArithmeticException e) {
            System.out.println("Catch block: divide by zero");
        } finally {
            System.out.println("Finally block always runs");
        }
    }
}
