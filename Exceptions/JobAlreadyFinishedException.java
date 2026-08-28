package Exceptions;

public class JobAlreadyFinishedException extends RuntimeException {
    public JobAlreadyFinishedException(String message) {
        super(message);
    }
}
