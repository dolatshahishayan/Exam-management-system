package ir.maktabsharif.exceptions;

public class NoUserFoundException extends RuntimeException{
    public NoUserFoundException(){
        super("No User Found");
    }
}
