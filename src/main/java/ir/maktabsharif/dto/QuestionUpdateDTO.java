package ir.maktabsharif.dto;

import ir.maktabsharif.model.Course;
import ir.maktabsharif.model.Exam;
import ir.maktabsharif.model.User;
import ir.maktabsharif.model.enums.QuestionType;
import jakarta.persistence.ManyToOne;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class QuestionUpdateDTO {
    private Integer id;
    private String text;
    private int defaultScore;
    private ExamDTO exam;
    private QuestionType questionType;
    private UserDTO creator;
    private CourseDTO course;
}
