package ir.maktabsharif.dto;

import ir.maktabsharif.model.Course;
import jakarta.persistence.ManyToOne;
import lombok.*;

import java.time.LocalDateTime;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class ExamSaveDTO {
    private String title;
    private String description;
    private LocalDateTime examDate;
    @ManyToOne
    private Course course;
}
