package ir.maktabsharif.exceptions;

public class NoExamCreatedException extends RuntimeException{
    public NoExamCreatedException(){
        super("No exam created");
    }
}
