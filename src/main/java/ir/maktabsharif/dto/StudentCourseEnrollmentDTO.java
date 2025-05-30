package ir.maktabsharif.dto;

import ir.maktabsharif.model.Course;
import ir.maktabsharif.model.Student;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class StudentCourseEnrollmentDTO {
    private Integer id;
    private StudentDTO student;
    private CourseDTO course;
}
