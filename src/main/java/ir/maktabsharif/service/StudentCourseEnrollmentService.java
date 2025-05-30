package ir.maktabsharif.service;

import ir.maktabsharif.base.service.BaseService;
import ir.maktabsharif.dto.StudentCourseEnrollmentFindDTO;
import ir.maktabsharif.dto.StudentCourseEnrollmentSaveDTO;
import ir.maktabsharif.dto.StudentCourseEnrollmentUpdateDTO;
import ir.maktabsharif.model.Course;
import ir.maktabsharif.model.Student;
import ir.maktabsharif.model.StudentCourseEnrollment;

public interface StudentCourseEnrollmentService extends BaseService<StudentCourseEnrollmentSaveDTO, StudentCourseEnrollmentUpdateDTO, StudentCourseEnrollmentFindDTO> {
    StudentCourseEnrollmentSaveDTO mapEntityToSaveDTO(StudentCourseEnrollment studentCourseEnrollment);
    StudentCourseEnrollmentFindDTO findByStudentAndCourse(Student student, Course course);
    StudentCourseEnrollment mapFindDTOToEntity(StudentCourseEnrollmentFindDTO studentCourseEnrollmentFindDTO);
}
