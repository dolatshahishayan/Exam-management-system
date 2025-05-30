package ir.maktabsharif.exceptions;

public class StudentAlreadyEnrolledException extends RuntimeException{
    public StudentAlreadyEnrolledException(){
        super("Student is already enrolled");
    }
}
