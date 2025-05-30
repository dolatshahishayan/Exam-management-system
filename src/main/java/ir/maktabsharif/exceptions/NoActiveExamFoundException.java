package ir.maktabsharif.exceptions;

public class NoActiveExamFoundException extends RuntimeException{
    public NoActiveExamFoundException(){
        super("No active exam found");
    }
}
