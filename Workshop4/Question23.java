package workshop4;

public class Question23 {

    static void checkStudent(int age, int marks) throws InvalidAgeException, InvalidMarksException {
        if (age < 18) {
            throw new InvalidAgeException("Student is too young");
        }
        if (marks < 0 || marks > 100) {
            throw new InvalidMarksException("Marks must be between 0 and 100");
        }
        System.out.println("Student is valid");
    }

    public static void main(String[] args) {

        try {
            checkStudent(20, 80);
            checkStudent(16, 70);
        } catch (InvalidAgeException e) {
            System.out.println("Age error: " + e.getMessage());
        } catch (InvalidMarksException e) {
            System.out.println("Marks error: " + e.getMessage());
        }

        try {
            checkStudent(22, 150);
        } catch (InvalidAgeException e) {
            System.out.println("Age error: " + e.getMessage());
        } catch (InvalidMarksException e) {
            System.out.println("Marks error: " + e.getMessage());
        }
    }
}
