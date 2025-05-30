package ir.maktabsharif.exceptions;

public class StudentAlreadyTakenExamException extends RuntimeException{
    public StudentAlreadyTakenExamException(){
        super("Student already taken exam");
    }
}
