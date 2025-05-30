package ir.maktabsharif.model;

import ir.maktabsharif.base.model.BaseEntity;
import jakarta.persistence.Entity;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class EssayQuestion extends Question{
    private int wordLimit;
    public EssayQuestion(String text, User creator) {
        super(text, creator);
    }
}
