package ir.maktabsharif.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class MultipleChoiceQuestionSaveDTO {
    private String text;
    private int defaultScore;
    private ExamDTO exam;
    private List<String> options;
    private int correctOptionIndex;
}
