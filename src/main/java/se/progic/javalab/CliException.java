package se.progic.javalab;

public class CliException extends RuntimeException {

    public CliException(Throwable cause) {
        super(cause);
    }

    public CliException(String message) {
        super(message);
    }
}
