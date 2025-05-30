package ir.maktabsharif.exceptions;

public class NoStudentFoundException extends RuntimeException{
    public NoStudentFoundException(){
        super("No student found");
    }
}
