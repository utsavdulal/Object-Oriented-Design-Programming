package workshop4;

public class Question20 {

    static void divide(int a, int b) throws Exception {
        try {
            int result = a / b;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            // new exception with the old one as cause
            throw new Exception("Calculation failed", e);
        }
    }

    public static void main(String[] args) {

        try {
            divide(10, 0);
        } catch (Exception e) {
            System.out.println("Message: " + e.getMessage());
            System.out.println("Cause: " + e.getCause());
        }
    }
}
