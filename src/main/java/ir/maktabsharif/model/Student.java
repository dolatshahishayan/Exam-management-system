package ir.maktabsharif.model;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@ToString
public class Student extends User{
    @OneToMany(mappedBy = "student")
    private List<ExamResult> examResults = new ArrayList<>();
    public boolean hasTakenExam(Exam exam) {
        return examResults.stream().anyMatch(result -> result.getExam().equals(exam));
    }
    public void saveAnswer(Integer questionId, String answer) {
        ExamResult activeExam = getActiveExam();
        if (activeExam == null) {
            throw new RuntimeException("No active exam found");
        }
        activeExam.saveAnswer(questionId, answer);
    }

    public void recordExamScore(Exam exam, double totalScore) {
        ExamResult result = examResults.stream()
                .filter(res -> res.getExam().equals(exam))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Exam result not found"));
        result.setScore(totalScore);
    }
    private ExamResult getActiveExam() {
        return examResults.stream()
                .filter(result -> !result.isCompleted())
                .findFirst()
                .orElse(null);
    }
}
