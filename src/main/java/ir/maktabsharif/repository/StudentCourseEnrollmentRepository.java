package ir.maktabsharif.repository;

import ir.maktabsharif.base.repository.CrudRepository;
import ir.maktabsharif.dto.StudentCourseEnrollmentFindDTO;
import ir.maktabsharif.model.Course;
import ir.maktabsharif.model.Student;
import ir.maktabsharif.model.StudentCourseEnrollment;

public interface StudentCourseEnrollmentRepository extends CrudRepository<StudentCourseEnrollment> {
    StudentCourseEnrollmentFindDTO findByStudentAndCourse(Student student, Course course);
}
