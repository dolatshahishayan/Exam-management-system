package ir.maktabsharif.repository;

import ir.maktabsharif.base.repository.CrudRepositoryImpl;
import ir.maktabsharif.model.EssayQuestion;
import jakarta.persistence.EntityManager;

public class EssayQuestionRepositoryImpl extends CrudRepositoryImpl<EssayQuestion> implements EssayQuestionRepository {
    public EssayQuestionRepositoryImpl(EntityManager em) {
        super(em);
    }

    @Override
    public Class<EssayQuestion> getEntityClass() {
        return EssayQuestion.class;
    }
}
