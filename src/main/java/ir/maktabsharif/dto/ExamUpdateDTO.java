package ir.maktabsharif.dto;

import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class ExamUpdateDTO {
    private Integer id;
    private String title;
    private String description;
    private LocalDateTime examDate;
    private int durationHours;
    private int durationMinutes;
    private CourseDTO course;
    private List<QuestionDTO> questions;
}
