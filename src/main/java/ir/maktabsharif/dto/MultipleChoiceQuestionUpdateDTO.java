package ir.maktabsharif.dto;

import ir.maktabsharif.model.Exam;
import jakarta.persistence.ManyToOne;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class MultipleChoiceQuestionUpdateDTO {
    private Integer id;
    private String text;
    private int defaultScore;
    private ExamDTO exam;
    private List<String> options;
    private int correctOptionIndex;
}
