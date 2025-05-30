package ir.maktabsharif.utility;

import ir.maktabsharif.repository.*;
import ir.maktabsharif.service.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import lombok.Getter;

public class ApplicationContext {
    private static ApplicationContext applicationContext;
    private static EntityManagerFactory entityManagerFactory;
    private static EntityManager entityManager;
    @Getter
    private static final AdminRepository adminRepository;
    @Getter
    private static final CourseRepository courseRepository;
    @Getter
    private static final EssayQuestionRepository essayQuestionRepository;
    @Getter
    private static final ExamRepository examRepository;
    @Getter
    private static final ExamResultRepository examResultRepository;
    @Getter
    private static final MultipleChoiceQuestionRepository multipleChoiceQuestionRepository;
    @Getter
    private static final QuestionRepository questionRepository;
    @Getter
    private static final StudentCourseEnrollmentRepository studentCourseEnrollmentRepository;
    @Getter
    private static final StudentRepository studentRepository;
    @Getter
    private static final TeacherRepository teacherRepository;
    @Getter
    private static final UserRepository userRepository;
    @Getter
    private static CourseService courseService;
    @Getter
    private static final ExamService examService;
    @Getter
    private static final ExamResultService examResultService;
    @Getter
    private static QuestionService questionService;
    @Getter
    private static StudentCourseEnrollmentService studentCourseEnrollmentService;
    @Getter
    private static StudentService studentService;
    @Getter
    private static TeacherService teacherService;
    @Getter
    private static final UserService userService;
    @Getter
    private static final ExamManager examManager;

    static {
        entityManager = getInstance().getEntityManager();
        adminRepository = new AdminRepositoryImpl(entityManager);
        courseRepository = new CourseRepositoryImpl(entityManager);
        essayQuestionRepository = new EssayQuestionRepositoryImpl(entityManager);
        examRepository = new ExamRepositoryImpl(entityManager);
        examResultRepository = new ExamResultRepositoryImpl(entityManager);
        multipleChoiceQuestionRepository = new MultipleChoiceQuestionRepositoryImpl(entityManager);
        questionRepository = new QuestionRepositoryImpl(entityManager);
        studentCourseEnrollmentRepository = new StudentCourseEnrollmentRepositoryImpl(entityManager);
        studentRepository = new StudentRepositoryImpl(entityManager);
        teacherRepository = new TeacherRepositoryImpl(entityManager);
        userRepository = new UserRepositoryImpl(entityManager);
        userService = new UserServiceImpl(userRepository);
        examService = new ExamServiceImpl(examRepository, courseService, questionService);
        examResultService = new ExamResultServiceImpl(examResultRepository);
        courseService = new CourseServiceImpl(courseRepository, teacherService, studentService, userService, questionService, studentCourseEnrollmentService);
        questionService = new QuestionServiceImpl(questionRepository, userService, examService, courseService);
        studentCourseEnrollmentService = new StudentCourseEnrollmentServiceImpl(studentCourseEnrollmentRepository);
        studentService = new StudentServiceImpl(studentRepository, examService, userService);
        teacherService = new TeacherServiceImpl(teacherRepository, userService);
        examManager = new ExamManager(examService, studentService, examResultService);
    }

    public static ApplicationContext getInstance() {
        if (applicationContext == null) {
            applicationContext = new ApplicationContext();
        }
        return applicationContext;
    }


    public EntityManagerFactory getEntityManagerFactory() {
        if (entityManagerFactory == null) {
            entityManagerFactory = Persistence.createEntityManagerFactory("default");
        }
        return entityManagerFactory;
    }


    public EntityManager getEntityManager() {
        if (entityManager == null) {
            entityManager = getEntityManagerFactory().createEntityManager();
        }
        return entityManager;
    }
}
