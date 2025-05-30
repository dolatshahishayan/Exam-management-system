package ir.maktabsharif.exceptions;

public class NoStudentCreatedException extends RuntimeException{
    public NoStudentCreatedException(){
        super("No student created");
    }
}
