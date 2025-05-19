package ir.maktabsharif.repository;

import ir.maktabsharif.base.repository.CrudRepositoryImpl;
import ir.maktabsharif.model.MultipleChoiceQuestion;
import jakarta.persistence.EntityManager;

public class MultipleChoiceQuestionRepositoryImpl extends CrudRepositoryImpl<MultipleChoiceQuestion> implements MultipleChoiceQuestionRepository {
    public MultipleChoiceQuestionRepositoryImpl(EntityManager em) {
        super(em);
    }

    @Override
    public Class<MultipleChoiceQuestion> getEntityClass() {
        return MultipleChoiceQuestion.class;
    }
}
