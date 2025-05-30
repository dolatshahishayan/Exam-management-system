package ir.maktabsharif.model;

import ir.maktabsharif.base.model.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Exam extends BaseEntity {
    private String title;
    private String description;
    private LocalDateTime examDate;
    private int durationHours;
    private int durationMinutes;
    @ManyToOne
    private Course course;
    @OneToMany
    private List<Question> questions;
public Exam(Integer id,String title, String description, LocalDateTime examDate, int durationHours, int durationMinutes) {
    super(id);
    this.title = title;
    this.description = description;
    this.examDate = examDate;
    this.durationHours = durationHours;
    this.durationMinutes = durationMinutes;
}
    public Exam(String title, String description, int durationMinutes, Course course) {
        this.title = title;
        this.description = description;
        this.durationMinutes = durationMinutes;
        this.course = course;
    }
public Exam(Integer id,String title,LocalDateTime examDate){
        super(id);
        this.title = title;
        this.examDate = examDate;
}
public Exam(Integer id,String title, String description,LocalDateTime examDate, int durationHours, int durationMinutes, Course course, List<Question> questions) {
        super(id);
        this.title = title;
        this.description = description;
        this.durationHours = durationHours;
        this.durationMinutes = durationMinutes;
        this.course = course;
        this.examDate = examDate;
        this.questions = questions;
}
    public int getDurationMinutes() {
        return (durationHours * 60) + durationMinutes;
    }
}
