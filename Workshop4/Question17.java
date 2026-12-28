package workshop4;

public class Question17 {

    // checked: we must write throws (or try-catch)
    static void checkedTest() throws MyCheckedException {
        throw new MyCheckedException("This is my checked exception");
    }

    // unchecked: no throws needed
    static void uncheckedTest() {
        throw new MyUncheckedException("This is my unchecked exception");
    }

    public static void main(String[] args) {

        try {
            checkedTest();
        } catch (MyCheckedException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        try {
            uncheckedTest();
        } catch (MyUncheckedException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}
