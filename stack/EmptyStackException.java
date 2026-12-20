package SulthanLibrary.stack;

/**
 * Unchecked exception thrown when attempting to inspect or pop
 * from an empty {@link SulthanStack}.
 */
public class EmptyStackException extends RuntimeException {

    /** Creates an exception with a default message. */
    public EmptyStackException() {
        super("Stack is empty");
    }

    /** Creates an exception with a custom detail message. */
    public EmptyStackException(String message) {
        super(message);
    }
}
