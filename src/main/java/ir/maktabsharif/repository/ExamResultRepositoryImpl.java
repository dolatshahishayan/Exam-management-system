package ir.maktabsharif.repository;

import ir.maktabsharif.base.repository.CrudRepositoryImpl;
import ir.maktabsharif.model.Exam;
import ir.maktabsharif.model.ExamResult;
import ir.maktabsharif.model.Student;
import jakarta.persistence.EntityManager;

import java.util.Optional;

public class ExamResultRepositoryImpl extends CrudRepositoryImpl<ExamResult> implements ExamResultRepository {
    public ExamResultRepositoryImpl(EntityManager em) {
        super(em);
    }

    @Override
    public Class<ExamResult> getEntityClass() {
        return ExamResult.class;
    }
    public ExamResult findOrCreateResult(Student student, Exam exam) {
        Optional<ExamResult> existingResult = em.createQuery(
                        "SELECT er FROM ExamResult er WHERE er.student = :student AND er.exam = :exam", ExamResult.class)
                .setParameter("student", student)
                .setParameter("exam", exam)
                .getResultStream()
                .findFirst();

        return existingResult.orElseGet(() -> {
            ExamResult newResult = new ExamResult(student, exam, 0, false,null);
            em.persist(newResult);
            return newResult;
        });
    }

}
