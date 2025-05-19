package ir.maktabsharif.model;

import ir.maktabsharif.base.model.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.ManyToOne;
import lombok.*;

import java.awt.*;
@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Question extends BaseEntity {
    private String text;
    private int defaultScore;
    @ManyToOne
    private Exam exam;

public Question(Integer questionId){
    super(questionId);
}
}
