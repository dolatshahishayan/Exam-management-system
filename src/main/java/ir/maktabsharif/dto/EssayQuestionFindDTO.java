package ir.maktabsharif.dto;

import ir.maktabsharif.model.Exam;
import jakarta.persistence.ManyToOne;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class EssayQuestionFindDTO {
    private Integer id;
    private String text;
    private int defaultScore;
    @ManyToOne
    private Exam exam;
    private int wordLimit;
}
