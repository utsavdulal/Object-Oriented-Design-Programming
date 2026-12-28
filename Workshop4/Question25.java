package workshop4;

public class Question25 {

    // throw = used inside a method to actually create and throw an exception
    static void checkMarks(int marks) {
        if (marks < 0) {
            throw new IllegalArgumentException("Marks cannot be negative");
        }
        System.out.println("Marks ok: " + marks);
    }

    // throws = written in the method heading, warns that the method may throw an exception
    static void checkAge(int age) throws Exception {
        if (age < 18) {
            throw new Exception("Age below 18");
        }
        System.out.println("Age ok: " + age);
    }

    public static void main(String[] args) {

        try {
            checkMarks(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("throw example: " + e.getMessage());
        }

        try {
            checkAge(10);
        } catch (Exception e) {
            System.out.println("throws example: " + e.getMessage());
        }
    }
}
