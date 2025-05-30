package ir.maktabsharif.repository;

import ir.maktabsharif.base.repository.CrudRepositoryImpl;
import ir.maktabsharif.dto.*;
import ir.maktabsharif.model.Course;
import ir.maktabsharif.model.Exam;
import ir.maktabsharif.model.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ExamRepositoryImpl extends CrudRepositoryImpl<Exam> implements ExamRepository {
    public ExamRepositoryImpl(EntityManager em) {
        super(em);
    }

    @Override
    public Class<Exam> getEntityClass() {
        return Exam.class;
    }
    @Override
    public List<ExamFindDTO> findByCourse(Course course) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Exam> query = cb.createQuery(Exam.class);
        Root<Exam> root = query.from(Exam.class);

        query.select(root).where(cb.equal(root.get("course"), course));

        List<Exam> resultList = em.createQuery(query).getResultList();
        List<ExamFindDTO> dtos = new ArrayList<>();

        for (Exam exam : resultList) {
            dtos.add(new ExamFindDTO(
                    exam.getId(),
                    exam.getTitle(),
                    exam.getDescription(),
                    exam.getExamDate(),
                    exam.getDurationHours(),
                    exam.getDurationMinutes(),
                    exam.getCourse(),
                    exam.getQuestions()
            ));
        }
        return dtos;
    }
    @Override
    public List<Exam> getActiveExamsForStudent(Student student) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Exam> query = cb.createQuery(Exam.class);
        Root<Exam> root = query.from(Exam.class);
        Predicate notTaken=null;
if (student.getExamResults()!=null) {
    notTaken = cb.not(root.get("id").in(
            student.getExamResults().stream()
                    .map(result -> result.getExam().getId())
                    .toList()
    ));
}

        Predicate isActive = cb.greaterThan(root.get("examDate"), LocalDateTime.now());

        query.select(root).where(cb.and(notTaken, isActive));

        return em.createQuery(query).getResultList();
    }



}
