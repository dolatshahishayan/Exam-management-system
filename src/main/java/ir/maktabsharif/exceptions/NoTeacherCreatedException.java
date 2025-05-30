package ir.maktabsharif.exceptions;

public class NoTeacherCreatedException extends RuntimeException{
    public NoTeacherCreatedException() {
        super("No teacher has been created");
    }
}
