package Exceptions;
// Defines an unchecked exception.
// Throws NotUniqueNameException when a name is not unique.
public class NotUniqueNameException extends RuntimeException {
    public NotUniqueNameException(String message) {
        // Invokes the RuntimeException constructor.
        super(message);
    }
}
