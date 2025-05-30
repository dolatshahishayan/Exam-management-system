package ir.maktabsharif.model;

import ir.maktabsharif.base.model.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class StudentAnswer extends BaseEntity {

    @ManyToOne
    private Student student;

    @ManyToOne
    private Exam exam;

    @ManyToOne
    private Question question;

    private String answer;

}
