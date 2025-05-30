package ir.maktabsharif.repository;

import ir.maktabsharif.base.repository.CrudRepository;
import ir.maktabsharif.dto.ExamFindDTO;
import ir.maktabsharif.model.Course;
import ir.maktabsharif.model.Exam;
import ir.maktabsharif.model.Student;
import jakarta.persistence.criteria.CriteriaBuilder;

import java.util.List;

public interface ExamRepository extends CrudRepository<Exam> {
    List<ExamFindDTO> findByCourse(Course course);
    List<Exam> getActiveExamsForStudent(Student student);
}
