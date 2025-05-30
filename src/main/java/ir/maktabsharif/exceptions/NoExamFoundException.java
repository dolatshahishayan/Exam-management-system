package ir.maktabsharif.exceptions;

public class NoExamFoundException extends RuntimeException{
    public NoExamFoundException(){
        super("No exam found");
    }
}
