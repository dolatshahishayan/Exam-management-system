package ir.maktabsharif.model;

import jakarta.persistence.Entity;
import lombok.*;

import java.util.List;
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class MultipleChoiceQuestion extends Question{
    private List<String> options;
    private int correctOptionIndex;
public MultipleChoiceQuestion(String description,User teacher,List<String> options,int correctOptionIndex) {
    super(description,teacher);
    this.options = options;
    this.correctOptionIndex = correctOptionIndex;
}
}
