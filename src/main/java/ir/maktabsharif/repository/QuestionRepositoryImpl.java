package ir.maktabsharif.repository;

import ir.maktabsharif.base.repository.CrudRepositoryImpl;
import ir.maktabsharif.model.Question;
import jakarta.persistence.EntityManager;

public class QuestionRepositoryImpl extends CrudRepositoryImpl<Question> implements QuestionRepository {
    public QuestionRepositoryImpl(EntityManager em) {
        super(em);
    }

    @Override
    public Class<Question> getEntityClass() {
        return Question.class;
    }
}
