package ir.maktabsharif.repository;

import ir.maktabsharif.base.repository.CrudRepositoryImpl;
import ir.maktabsharif.model.Answer;
import jakarta.persistence.EntityManager;

public class AnswerRepositoryImpl extends CrudRepositoryImpl<Answer> implements AnswerRepository {
    public AnswerRepositoryImpl(EntityManager em) {
        super(em);
    }

    @Override
    public Class<Answer> getEntityClass() {
        return Answer.class;
    }
}
