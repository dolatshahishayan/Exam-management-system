package ir.maktabsharif.model;

import ir.maktabsharif.base.model.BaseEntity;
import ir.maktabsharif.model.enums.QuestionType;
import jakarta.persistence.*;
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
    @Enumerated(EnumType.STRING)
    private QuestionType questionType;
    @ManyToOne
    private User creator;
    @ManyToOne
    private Course course;
    public Question(Integer questionId, String text, int defaultScore, Exam exam, User creator, Course course,QuestionType questionType) {
        super(questionId);
        this.text = text;
        this.defaultScore = defaultScore;
        this.exam = exam;
        this.creator = creator;
        this.course = course;
        this.questionType = questionType;
    }
    public Question(String text,User creator){
        this.text = text;
        this.creator = creator;
    }
    public Question(Integer id,String text,QuestionType questionType){
        super(id);
        this.text = text;
        this.questionType = questionType;
    }
}
