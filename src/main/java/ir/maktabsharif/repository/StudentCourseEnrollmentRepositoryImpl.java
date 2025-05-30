package ir.maktabsharif.repository;

import ir.maktabsharif.base.repository.CrudRepositoryImpl;
import ir.maktabsharif.dto.StudentCourseEnrollmentFindDTO;
import ir.maktabsharif.model.Course;
import ir.maktabsharif.model.Student;
import ir.maktabsharif.model.StudentCourseEnrollment;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

import java.util.List;

public class StudentCourseEnrollmentRepositoryImpl extends CrudRepositoryImpl<StudentCourseEnrollment> implements StudentCourseEnrollmentRepository {
    public StudentCourseEnrollmentRepositoryImpl(EntityManager em) {
        super(em);
    }

    @Override
    public Class<StudentCourseEnrollment> getEntityClass() {
        return StudentCourseEnrollment.class;
    }

    @Override
    public StudentCourseEnrollmentFindDTO findByStudentAndCourse(Student student, Course course) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<StudentCourseEnrollment> query = cb.createQuery(StudentCourseEnrollment.class);
        Root<StudentCourseEnrollment> root = query.from(StudentCourseEnrollment.class);

        query.select(root).where(cb.equal(root.get("student"), student), cb.equal(root.get("course"), course));

        List<StudentCourseEnrollment> results = em.createQuery(query).getResultList();
        return results.isEmpty() ? null : new StudentCourseEnrollmentFindDTO(results.getFirst().getId(),results.getFirst().getStudent(), results.getFirst().getCourse());
    }
}
