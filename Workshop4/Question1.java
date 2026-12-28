package workshop4;

public class Question1 {

    static void keepCalling() {
        keepCalling();   // calls itself forever
    }

    public static void main(String[] args) {

        // Exception = problem in our program, we can handle it
        try {
            int a = 10 / 0;
        } catch (Exception e) {
            System.out.println("Exception caught: " + e);
        }

        // Error = serious problem of the JVM, we should not normally handle it
        try {
            keepCalling();
        } catch (Error e) {
            System.out.println("Error caught: " + e);
        }
    }
}
