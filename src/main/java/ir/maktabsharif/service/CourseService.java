package ir.maktabsharif.service;

import ir.maktabsharif.base.service.BaseService;
import ir.maktabsharif.dto.CourseFindDTO;
import ir.maktabsharif.dto.CourseSaveDTO;
import ir.maktabsharif.dto.CourseUpdateDTO;
import ir.maktabsharif.model.Course;

import java.util.List;

public interface CourseService extends BaseService<CourseSaveDTO, CourseUpdateDTO, CourseFindDTO> {
    CourseFindDTO createCourse(CourseSaveDTO courseSaveDTO);

    void assignTeacherToCourse(Integer courseId, Integer teacherId);

    void enrollStudentInCourse(Integer courseId, Integer studentId);

    Course mapFindDTOToEntity(CourseFindDTO courseFindDTO);

    void removeTeacherFromCourse(Integer courseId);

    void removeStudentFromCourse(Integer courseId, Integer studentId);

    List<CourseFindDTO> getTeacherCourses(Integer teacherId);
    void addQuestionToBank(Integer courseId, Integer questionId);
    void removeQuestionFromBank(Integer courseId, Integer questionId);
    List<CourseFindDTO> getStudentCourses(Integer studentId);
}
