package ir.maktabsharif.exceptions;

public class NoStudentEnrolledException extends RuntimeException{
    public NoStudentEnrolledException() {
        super("No student enrolled");
    }
}
