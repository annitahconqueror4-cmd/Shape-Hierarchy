package vu.shapeHierarchy;

public class InvalidShapeException extends Exception {
    public InvalidShapeException() {
        super("Invalid shape dimensions");
    }

    public InvalidShapeException(String message) {
        super(message);
    }
}
