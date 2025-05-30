package ir.maktabsharif.model;

import ir.maktabsharif.base.model.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.*;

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

    private double score;

    private boolean isFinalized;
    @OneToMany
    private List<StudentAnswer> studentAnswers;
    public ExamResult(Integer id,Student student, Exam exam, double score,boolean isFinalized) {
        super(id);
        this.student = student;
        this.exam = exam;
        this.score = score;
        this.isFinalized = isFinalized;
    }

    public void finalizeResult() {
        this.isFinalized = true;
    }

    public boolean isFinalized() {
        return isFinalized;
    }
    public void saveAnswer(Student student,Exam exam,Question question, String answer) {
        if (this.isFinalized) {
            throw new IllegalStateException("Cannot save answer. Exam is already finalized.");
        }

        StudentAnswer studentAnswer = new StudentAnswer(student,exam, question, answer);
        studentAnswers.add(studentAnswer);
    }
}
