package ir.maktabsharif.repository;

import ir.maktabsharif.base.repository.CrudRepository;
import ir.maktabsharif.model.Exam;
import ir.maktabsharif.model.ExamResult;
import ir.maktabsharif.model.Student;

public interface ExamResultRepository extends CrudRepository<ExamResult> {
    ExamResult findOrCreateResult(Student student, Exam exam);
}
