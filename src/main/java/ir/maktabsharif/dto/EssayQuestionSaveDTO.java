package ir.maktabsharif.dto;

import ir.maktabsharif.model.Exam;
import jakarta.persistence.ManyToOne;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class EssayQuestionSaveDTO {
    private String text;
    private int defaultScore;
    private ExamDTO exam;
    private int wordLimit;
}
