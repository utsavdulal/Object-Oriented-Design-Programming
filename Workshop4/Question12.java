package workshop4;

public class Question12 {

    static int testTry() {
        try {
            return 1;
        } finally {
            System.out.println("finally runs after return in try");
        }
    }

    static int testCatch() {
        try {
            int a = 10 / 0;
            return 1;
        } catch (ArithmeticException e) {
            return 2;
        } finally {
            System.out.println("finally runs after return in catch");
        }
    }

    public static void main(String[] args) {

        System.out.println("testTry returned " + testTry());
        System.out.println("testCatch returned " + testCatch());
    }
}
