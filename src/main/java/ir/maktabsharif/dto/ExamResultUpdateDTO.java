package ir.maktabsharif.dto;

import ir.maktabsharif.model.Exam;
import ir.maktabsharif.model.Student;
import ir.maktabsharif.model.StudentAnswer;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class ExamResultUpdateDTO {
    private Integer id;
    private Student student;
    private Exam exam;
    private double score;
    private boolean isFinalized;
    private List<StudentAnswer> studentAnswers;
}
