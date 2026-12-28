package workshop4;

// extends RuntimeException so it is an UNCHECKED exception
public class MyUncheckedException extends RuntimeException {

    public MyUncheckedException(String message) {
        super(message);
    }
}
