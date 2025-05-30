package ir.maktabsharif.dto;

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
