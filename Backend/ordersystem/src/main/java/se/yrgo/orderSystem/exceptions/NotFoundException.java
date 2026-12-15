package se.yrgo.orderSystem.exceptions;

public class NotFoundException extends RuntimeException {
    public static final long serialVersionUID = 0xDEADBEEFL;

    public NotFoundException() {
    }

    public NotFoundException(String message) {
        super(message);
    }

    public NotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

}
