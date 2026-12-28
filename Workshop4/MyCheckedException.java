package workshop4;

// extends Exception so it is a CHECKED exception
public class MyCheckedException extends Exception {

    public MyCheckedException(String message) {
        super(message);
    }
}
