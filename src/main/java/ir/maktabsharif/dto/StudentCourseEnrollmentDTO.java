package ir.maktabsharif.dto;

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
