package ir.maktabsharif.dto;

import ir.maktabsharif.model.StudentAnswer;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class ExamResultDTO {
    private Integer id;
    private StudentDTO student;
    private ExamDTO exam;
    private double score;
    private boolean isFinalized;
    private List<StudentAnswer> studentAnswers;
}
