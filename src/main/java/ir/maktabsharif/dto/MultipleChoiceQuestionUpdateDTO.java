package ir.maktabsharif.dto;

import ir.maktabsharif.model.Exam;
import jakarta.persistence.ManyToOne;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class MultipleChoiceQuestionUpdateDTO {
    private Integer id;
    private String text;
    private int defaultScore;
    @ManyToOne
    private Exam exam;
    private String option1;
    private String option2;
    private String option3;
    private String option4;
    private String correctOption;
}
