package ir.maktabsharif.service;

import ir.maktabsharif.base.service.BaseServiceImpl;
import ir.maktabsharif.dto.CourseDTO;
import ir.maktabsharif.dto.TeacherFindDTO;
import ir.maktabsharif.dto.TeacherSaveDTO;
import ir.maktabsharif.dto.TeacherUpdateDTO;
import ir.maktabsharif.exceptions.NoTeacherCreatedException;
import ir.maktabsharif.exceptions.UserExistsException;
import ir.maktabsharif.model.Course;
import ir.maktabsharif.model.Teacher;
import ir.maktabsharif.model.enums.Status;
import ir.maktabsharif.repository.TeacherRepository;
import ir.maktabsharif.utility.ValidationUtil;

import java.util.List;

public class TeacherServiceImpl extends BaseServiceImpl<TeacherSaveDTO, TeacherUpdateDTO, TeacherFindDTO, Teacher, TeacherRepository> implements TeacherService {
    protected final UserService userService;
    public TeacherServiceImpl(TeacherRepository repository, UserService userService) {
        super(repository);
        this.userService = userService;
    }

    @Override
    public void register(TeacherSaveDTO teacherSaveDTO) {
        Teacher teacher = mapSaveDTOToEntity(teacherSaveDTO);
        if (userService.existsByUsername(teacher.getUsername())){
            throw new UserExistsException();
        }
        teacher.setStatus(Status.PENDING);
        boolean validate= ValidationUtil.validate(mapEntityToSaveDTO(teacher));
        if (validate){
            save(mapEntityToSaveDTO(teacher));
            return;
        }
        throw new NoTeacherCreatedException();
    }

    @Override
    public Teacher mapSaveDTOToEntity(TeacherSaveDTO teacherSaveDTO) {
        return new Teacher(teacherSaveDTO.getFirstName(), teacherSaveDTO.getLastName(),teacherSaveDTO.getUsername(),teacherSaveDTO.getPassword(), teacherSaveDTO.getRole());
    }
    @Override
    public Teacher mapUpdateDTOToEntity(TeacherUpdateDTO teacherUpdateDTO) {
        List<Course> courses=null;
        if (teacherUpdateDTO.getCourse()!=null) {
            courses = teacherUpdateDTO.getCourse().stream()
                    .map(courseDTO -> new Course(
                            courseDTO.getId(),
                            courseDTO.getTitle(),
                            courseDTO.getDescription(),
                            courseDTO.getStartDate(),
                            courseDTO.getEndDate()
                    ))
                    .toList();
        }
        return new Teacher(
                teacherUpdateDTO.getFirstName(),
                teacherUpdateDTO.getLastName(),
                teacherUpdateDTO.getUsername(),
                teacherUpdateDTO.getPassword(),
                teacherUpdateDTO.getRole(),
                teacherUpdateDTO.getStatus(),
                courses
        );
    }

    @Override
    public TeacherFindDTO mapEntityToFindDTO(Teacher teacher) {
        return new TeacherFindDTO(teacher.getId(), teacher.getFirstName(), teacher.getLastName(),teacher.getUsername(),teacher.getPassword(), teacher.getRole(), teacher.getStatus(),teacher.getCourses());
    }

    @Override
    public Teacher mapFindDTOToEntity(TeacherFindDTO teacherFindDTO) {
        return new Teacher(teacherFindDTO.getFirstName(), teacherFindDTO.getLastName(),teacherFindDTO.getUsername(),teacherFindDTO.getPassword(), teacherFindDTO.getRole(), teacherFindDTO.getStatus(),teacherFindDTO.getCourse());
    }
    @Override
    public TeacherSaveDTO mapEntityToSaveDTO(Teacher teacher) {
        return new TeacherSaveDTO(
                teacher.getFirstName(),
                teacher.getLastName(),
                teacher.getUsername(),
                teacher.getPassword(),
                teacher.getRole(),
                teacher.getStatus()
        );
    }
    @Override
    public TeacherUpdateDTO mapEntityToUpdateDTO(Teacher teacher) {
        List<CourseDTO> courses=null;
        if (teacher.getCourses()!=null) {
            courses = teacher.getCourses().stream()
                    .map(course -> new CourseDTO(
                            course.getId(),
                            course.getTitle(),
                            course.getDescription(),
                            course.getStartDate(),
                            course.getEndDate()
                    ))
                    .toList();
        }
        return new TeacherUpdateDTO(
                teacher.getId(),
                teacher.getFirstName(),
                teacher.getLastName(),
                teacher.getUsername(),
                teacher.getPassword(),
                teacher.getRole(),
                teacher.getStatus(),
                courses
        );
    }

}
