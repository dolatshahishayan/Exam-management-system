package ir.maktabsharif.repository;

import ir.maktabsharif.base.repository.CrudRepository;
import ir.maktabsharif.dto.CourseFindDTO;
import ir.maktabsharif.model.Course;
import ir.maktabsharif.model.User;
import ir.maktabsharif.model.records.ResultTSQ;

import java.util.List;

public interface CourseRepository extends CrudRepository<Course> {
    List<CourseFindDTO> findByTeacher(User teacher);
    List<CourseFindDTO> findByStudent(Integer studentId);
    ResultTSQ getResult(Course course);
}
