package ir.maktabsharif.exceptions;

public class NoTeacherAssignedToCourseException extends RuntimeException {
    public NoTeacherAssignedToCourseException() {
        super("No teacher assigned to course");
    }
}
