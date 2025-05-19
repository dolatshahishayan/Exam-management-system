package ir.maktabsharif.model;

import ir.maktabsharif.base.model.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.*;

import java.util.ArrayList;
import java.util.List;
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class ExamResult extends BaseEntity {
    @ManyToOne
    private Student student;
    @ManyToOne
    private Exam exam;
    @OneToMany(mappedBy = "examResult")
    private List<Answer> answers = new ArrayList<>();
    private double score;
    private boolean completed;

    public void saveAnswer(Integer questionId, String answerText) {
        Answer answer = new Answer(this, questionId, answerText);
        answers.add(answer);
    }

    public void setScore(double score) {
        this.score = score;
        this.completed = true;
    }

}
