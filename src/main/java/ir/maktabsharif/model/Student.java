package ir.maktabsharif.model;

import ir.maktabsharif.model.enums.Role;
import ir.maktabsharif.model.enums.Status;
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
public class Student extends User {
    @OneToMany(mappedBy = "student")
    private List<ExamResult> examResults = new ArrayList<>();
    @OneToMany(mappedBy = "student")
    private List<StudentCourseEnrollment> studentCourseEnrollments;
    @ManyToOne
    private Exam activeExam;

    public Student(String firstName, String lastName, String username, String password, Role role, Status status, List<StudentCourseEnrollment> studentCourseEnrollments) {
        super(firstName, lastName, username, password, role, status);
        this.studentCourseEnrollments = studentCourseEnrollments;
    }

    public Student(String firstName, String lastName, String username, String password, Role role, Status status, List<StudentCourseEnrollment> studentCourseEnrollments, List<ExamResult> examResults) {
        super(firstName, lastName, username, password, role, status);
        this.examResults = examResults;
        this.studentCourseEnrollments = studentCourseEnrollments;
    }public Student(String firstName, String lastName, String username, String password, Role role, Status status) {
        super(firstName, lastName, username, password, role, status);
    }

    public Student(Integer id, String firstName, String lastName, String username) {
        super(firstName, lastName, username);
        this.setId(id);
    }

    public Student(String firstName, String lastName, String username, String password, Role role) {
        super(firstName, lastName, username, password, role);
    }

    public boolean hasTakenExam(Exam exam) {
        return examResults.stream().anyMatch(result -> result.getExam().equals(exam));
    }

    public void recordExamScore(Exam exam, double totalScore) {
        ExamResult result = examResults.stream()
                .filter(res -> res.getExam().equals(exam))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Exam result not found"));
        result.setScore(totalScore);
    }

}
