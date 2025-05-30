package ir.maktabsharif.exceptions;

public class NoCourseCreatedException extends RuntimeException{
    public NoCourseCreatedException(){
        super("No course created");
    }
}
