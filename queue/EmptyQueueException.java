package SulthanLibrary.queue;

/**
 * Unchecked exception thrown when attempting to read or remove
 * from an empty {@link SulthanQueue}.
 */
public class EmptyQueueException extends RuntimeException {

    /** Creates an exception with a default message. */
    public EmptyQueueException() {
        super("Queue is empty");
    }

    /** Creates an exception with a custom detail message. */
    public EmptyQueueException(String message) {
        super(message);
    }
}
