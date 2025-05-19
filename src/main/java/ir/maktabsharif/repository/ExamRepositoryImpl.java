package ir.maktabsharif.repository;

import ir.maktabsharif.base.repository.CrudRepositoryImpl;
import ir.maktabsharif.model.Exam;
import jakarta.persistence.EntityManager;

public class ExamRepositoryImpl extends CrudRepositoryImpl<Exam> implements ExamRepository {
    public ExamRepositoryImpl(EntityManager em) {
        super(em);
    }

    @Override
    public Class<Exam> getEntityClass() {
        return Exam.class;
    }
}
