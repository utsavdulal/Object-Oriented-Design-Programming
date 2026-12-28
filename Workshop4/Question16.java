package workshop4;

public class Question16 {

    static void divide() {
        try {
            int a = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("divide() caught it first");
            throw e;   // rethrow
        }
    }

    public static void main(String[] args) {

        try {
            divide();
        } catch (ArithmeticException e) {
            System.out.println("main caught the rethrown exception");
        }
    }
}
