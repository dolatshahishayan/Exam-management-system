package ir.maktabsharif.exceptions;

public class NoQuestionFoundException extends RuntimeException {
    public NoQuestionFoundException() {
        super("No question found");
    }
}
