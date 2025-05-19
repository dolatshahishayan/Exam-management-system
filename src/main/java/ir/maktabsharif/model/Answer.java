package ir.maktabsharif.model;

import ir.maktabsharif.base.model.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@ToString
public class Answer extends BaseEntity {
    @ManyToOne
    private ExamResult examResult;

    @ManyToOne
    private Question question;

    private String answerText;

    public Answer(ExamResult examResult, Integer questionId, String answerText) {
        this.examResult = examResult;
        this.question = new Question(questionId);
        this.answerText = answerText;
    }
}
