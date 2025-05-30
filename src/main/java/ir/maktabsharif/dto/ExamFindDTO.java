package ir.maktabsharif.dto;

import ir.maktabsharif.model.Course;
import ir.maktabsharif.model.Question;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class ExamFindDTO {
    private Integer id;
    private String title;
    private String description;
    private LocalDateTime examDate;
    private int durationHours;
    private int durationMinutes;
    private Course course;
    private List<Question> questions;
}
