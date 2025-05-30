package ir.maktabsharif.service;

import ir.maktabsharif.base.service.BaseServiceImpl;
import ir.maktabsharif.dto.*;
import ir.maktabsharif.exceptions.NoCourseCreatedException;
import ir.maktabsharif.exceptions.NoStudentEnrolledException;
import ir.maktabsharif.exceptions.NoTeacherAssignedToCourseException;
import ir.maktabsharif.exceptions.StudentAlreadyEnrolledException;
import ir.maktabsharif.model.*;
import ir.maktabsharif.model.records.ResultTSQ;
import ir.maktabsharif.repository.CourseRepository;
import ir.maktabsharif.utility.ValidationUtil;

import java.util.List;
import java.util.Objects;

public class CourseServiceImpl extends BaseServiceImpl<CourseSaveDTO, CourseUpdateDTO, CourseFindDTO, Course, CourseRepository> implements CourseService {
    protected final TeacherService teacherService;
    protected final StudentService studentService;
    protected final UserService userService;
    protected final QuestionService questionService;
    protected final StudentCourseEnrollmentService studentCourseEnrollmentService;

    public CourseServiceImpl(CourseRepository repository, TeacherService teacherService, StudentService studentService, UserService userService, QuestionService questionService, StudentCourseEnrollmentService studentCourseEnrollmentService) {
        super(repository);
        this.teacherService = teacherService;
        this.studentService = studentService;
        this.userService = userService;
        this.questionService = questionService;
        this.studentCourseEnrollmentService = studentCourseEnrollmentService;
    }


    @Override
    public CourseFindDTO createCourse(CourseSaveDTO courseSaveDTO) {
        boolean validate = ValidationUtil.validate(courseSaveDTO);
        if (validate) {
            return save(courseSaveDTO);
        }
        throw new NoCourseCreatedException();
    }

    @Override
    public void assignTeacherToCourse(Integer courseId, Integer teacherId) {
        Course course = mapFindDTOToEntity(findById(courseId));
        Teacher teacher = teacherService.mapFindDTOToEntity(teacherService.findById(teacherId));
        if (Objects.isNull(course.getTeacher())) {
            course.setTeacher(teacher);
            update(mapEntityToUpdateDTO(course));
        }
        throw new NoTeacherAssignedToCourseException();
    }

    @Override
    public void enrollStudentInCourse(Integer courseId, Integer studentId) {
        Course course = mapFindDTOToEntity(findById(courseId));

        Student student = studentService.mapFindDTOToEntity(studentService.findById(studentId));
        boolean alreadyEnrolled = false;
        if (course.getEnrollments() != null) {
            alreadyEnrolled = course.getEnrollments().stream()
                    .anyMatch(enrollment -> enrollment.getStudent().equals(student));
        }
        if (alreadyEnrolled) {
            throw new StudentAlreadyEnrolledException();
        }

        StudentCourseEnrollment enrollment = new StudentCourseEnrollment(student, course);
        course.getEnrollments().add(enrollment);
        student.getStudentCourseEnrollments().add(enrollment);
        StudentCourseEnrollmentSaveDTO studentCourseEnrollmentSaveDTO = studentCourseEnrollmentService.mapEntityToSaveDTO(enrollment);
        boolean validate = ValidationUtil.validate(studentCourseEnrollmentSaveDTO);
        if (validate) {
            studentCourseEnrollmentService.save(studentCourseEnrollmentSaveDTO);
        }
        update(mapEntityToUpdateDTO(course));
        studentService.update(studentService.mapEntityToUpdateDTO(student));
    }

    @Override
    public Course mapSaveDTOToEntity(CourseSaveDTO courseSaveDTO) {
        return new Course(courseSaveDTO.getTitle(), courseSaveDTO.getDescription(), courseSaveDTO.getStartDate(), courseSaveDTO.getEndDate());
    }

    public Course mapUpdateDTOToEntity(CourseUpdateDTO courseUpdateDTO) {
        Course course = new Course();
        course.setTitle(courseUpdateDTO.getTitle());
        course.setDescription(courseUpdateDTO.getDescription());
        course.setStartDate(courseUpdateDTO.getStartDate());
        course.setEndDate(courseUpdateDTO.getEndDate());

        Teacher teacher = new Teacher(
                courseUpdateDTO.getTeacher().getId(),
                courseUpdateDTO.getTeacher().getFirstName(),
                courseUpdateDTO.getTeacher().getLastName()
        );
        course.setTeacher(teacher);
        List<StudentCourseEnrollment> enrollments=null;
if (courseUpdateDTO.getEnrollments()!=null) {
    enrollments = courseUpdateDTO.getEnrollments().stream()
            .map(enrollment -> new StudentCourseEnrollment(
                    new Student(
                            enrollment.getStudent().getId(),
                            enrollment.getStudent().getFirstName(),
                            enrollment.getStudent().getLastName(),
                            enrollment.getStudent().getUsername()
                    ),
                    course
            ))
            .toList();
}
        course.setEnrollments(enrollments);
        List<Question> questions=null;
if (course.getQuestions()!=null) {
    questions = courseUpdateDTO.getQuestions().stream()
            .map(question -> new Question(
                    question.getId(),
                    question.getText(),
                    question.getDefaultScore(),
                    new Exam(
                            question.getExam().getId(),
                            question.getExam().getTitle(),
                            question.getExam().getExamDate()
                    ),
                    new User(
                            question.getCreator().getId(),
                            question.getCreator().getFirstName(),
                            question.getCreator().getLastName(),
                            question.getCreator().getUsername(),
                            question.getCreator().getPassword(),
                            question.getCreator().getRole()
                    ), course,
                    question.getQuestionType()


            ))
            .toList();
}
        course.setQuestions(questions);

        return course;
    }

    @Override
    public CourseFindDTO mapEntityToFindDTO(Course course) {
        return new CourseFindDTO(
                course.getId(),
                course.getTitle(),
                course.getDescription(),
                course.getStartDate(),
                course.getEndDate(),
                course.getTeacher(),
                course.getEnrollments(),
                course.getQuestions()
        );
    }

    @Override
    public Course mapFindDTOToEntity(CourseFindDTO courseFindDTO) {
        return new Course(courseFindDTO.getTitle(), courseFindDTO.getDescription(), courseFindDTO.getStartDate(), courseFindDTO.getEndDate(), courseFindDTO.getTeacher(), courseFindDTO.getEnrollments(), courseFindDTO.getQuestions());
    }

    @Override
    public CourseSaveDTO mapEntityToSaveDTO(Course course) {
        return new CourseSaveDTO(course.getTitle(), course.getDescription(), course.getStartDate(), course.getEndDate());
    }

    @Override
    public CourseUpdateDTO mapEntityToUpdateDTO(Course course) {
        ResultTSQ resultTSQ = repository.getResult(course);

        return new CourseUpdateDTO(
                course.getId(),
                course.getTitle(),
                course.getDescription(),
                course.getStartDate(),
                course.getEndDate(),
                resultTSQ.teacherDTO(),
                resultTSQ.enrollmentDTOs(),
                resultTSQ.questionDTOs()
        );
    }


    @Override
    public void removeTeacherFromCourse(Integer courseId) {
        Course course = mapFindDTOToEntity(findById(courseId));
        if (course.getTeacher() == null) {
            throw new NoTeacherAssignedToCourseException();
        }
        course.setTeacher(null);
        update(mapEntityToUpdateDTO(course));
    }

    @Override
    public void removeStudentFromCourse(Integer courseId, Integer studentId) {
        Course course = mapFindDTOToEntity(findById(courseId));

        Student student = studentService.mapFindDTOToEntity(studentService.findById(studentId));

        StudentCourseEnrollment enrollment = studentCourseEnrollmentService.mapFindDTOToEntity(studentCourseEnrollmentService.findByStudentAndCourse(student, course));
        if (enrollment == null) {
            throw new NoStudentEnrolledException();
        }

        course.getEnrollments().remove(enrollment);
        student.getStudentCourseEnrollments().remove(enrollment);

        studentCourseEnrollmentService.delete(enrollment.getId());
        update(mapEntityToUpdateDTO(course));
        studentService.update(studentService.mapEntityToUpdateDTO(student));
    }

    @Override
    public List<CourseFindDTO> getTeacherCourses(Integer teacherId) {
        User teacher = userService.mapFindDTOToEntity(userService.findById(teacherId));
        return repository.findByTeacher(teacher);

    }

    @Override
    public void addQuestionToBank(Integer courseId, Integer questionId) {
        Course course = mapFindDTOToEntity(findById(courseId));

        Question question = questionService.mapFindDTOToEntity(questionService.findById(questionId));

        course.getQuestions().add(question);
        update(mapEntityToUpdateDTO(course));
    }

    @Override
    public void removeQuestionFromBank(Integer courseId, Integer questionId) {
        Course course = mapFindDTOToEntity(findById(courseId));

        Question question = questionService.mapFindDTOToEntity(questionService.findById(questionId));

        course.getQuestions().remove(question);
        update(mapEntityToUpdateDTO(course));
    }

    @Override
    public List<CourseFindDTO> getStudentCourses(Integer studentId) {
        return repository.findByStudent(studentId);
    }

}
