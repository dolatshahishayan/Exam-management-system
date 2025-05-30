package ir.maktabsharif.dto;

import ir.maktabsharif.model.Question;
import ir.maktabsharif.model.Student;
import ir.maktabsharif.model.StudentCourseEnrollment;
import ir.maktabsharif.model.Teacher;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class CourseFindDTO {
    private Integer id;
    private String title;
    private String description;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private Teacher teacher;
    private List<StudentCourseEnrollment> enrollments;
    private List<Question> questions;
}
