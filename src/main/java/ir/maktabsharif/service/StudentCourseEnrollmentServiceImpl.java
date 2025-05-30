package ir.maktabsharif.service;

import ir.maktabsharif.base.service.BaseService;
import ir.maktabsharif.base.service.BaseServiceImpl;
import ir.maktabsharif.dto.StudentCourseEnrollmentFindDTO;
import ir.maktabsharif.dto.StudentCourseEnrollmentSaveDTO;
import ir.maktabsharif.dto.StudentCourseEnrollmentUpdateDTO;
import ir.maktabsharif.model.Course;
import ir.maktabsharif.model.Student;
import ir.maktabsharif.model.StudentCourseEnrollment;
import ir.maktabsharif.repository.StudentCourseEnrollmentRepository;

public class StudentCourseEnrollmentServiceImpl extends BaseServiceImpl<StudentCourseEnrollmentSaveDTO, StudentCourseEnrollmentUpdateDTO, StudentCourseEnrollmentFindDTO, StudentCourseEnrollment, StudentCourseEnrollmentRepository> implements StudentCourseEnrollmentService {
    public StudentCourseEnrollmentServiceImpl(StudentCourseEnrollmentRepository repository) {
        super(repository);
    }

    @Override
    public StudentCourseEnrollment mapSaveDTOToEntity(StudentCourseEnrollmentSaveDTO studentCourseEnrollmentSaveDTO) {
        return new StudentCourseEnrollment(studentCourseEnrollmentSaveDTO.getStudent(),studentCourseEnrollmentSaveDTO.getCourse());
    }

    @Override
    public StudentCourseEnrollment mapUpdateDTOToEntity(StudentCourseEnrollmentUpdateDTO studentCourseEnrollmentUpdateDTO) {
        return new StudentCourseEnrollment(studentCourseEnrollmentUpdateDTO.getStudent(),studentCourseEnrollmentUpdateDTO.getCourse());
    }

    @Override
    public StudentCourseEnrollmentFindDTO mapEntityToFindDTO(StudentCourseEnrollment studentCourseEnrollment) {
        return new StudentCourseEnrollmentFindDTO(studentCourseEnrollment.getId(),studentCourseEnrollment.getStudent(),studentCourseEnrollment.getCourse());
    }

    @Override
    public StudentCourseEnrollment mapFindDTOToEntity(StudentCourseEnrollmentFindDTO studentCourseEnrollmentFindDTO) {
        return new StudentCourseEnrollment(studentCourseEnrollmentFindDTO.getStudent(),studentCourseEnrollmentFindDTO.getCourse());
    }

    @Override
    public StudentCourseEnrollmentSaveDTO mapEntityToSaveDTO(StudentCourseEnrollment studentCourseEnrollment) {
        return new StudentCourseEnrollmentSaveDTO(studentCourseEnrollment.getStudent(),studentCourseEnrollment.getCourse());
    }

    @Override
    public StudentCourseEnrollmentUpdateDTO mapEntityToUpdateDTO(StudentCourseEnrollment studentCourseEnrollment) {
        return new StudentCourseEnrollmentUpdateDTO(studentCourseEnrollment.getId(),studentCourseEnrollment.getStudent(),studentCourseEnrollment.getCourse());
    }

    @Override
    public StudentCourseEnrollmentFindDTO findByStudentAndCourse(Student student, Course course) {
        return repository.findByStudentAndCourse(student,course);
    }
}
