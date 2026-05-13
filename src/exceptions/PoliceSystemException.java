package exceptions;
public class PoliceSystemException extends Exception {

    public PoliceSystemException(String message) {
        super(message);
    }

    public PoliceSystemException(String message, Throwable cause) {
        super(message, cause);
    }
}
