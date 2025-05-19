package ir.maktabsharif.model;

import ir.maktabsharif.base.model.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.*;

import java.time.LocalDateTime;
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
    @ManyToOne
    private Course course;

}
