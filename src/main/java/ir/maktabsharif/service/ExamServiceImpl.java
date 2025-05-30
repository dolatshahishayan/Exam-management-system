package ir.maktabsharif.service;

import ir.maktabsharif.base.service.BaseServiceImpl;
import ir.maktabsharif.dto.*;
import ir.maktabsharif.exceptions.NoExamCreatedException;
import ir.maktabsharif.exceptions.NoQuestionFoundException;
import ir.maktabsharif.model.*;
import ir.maktabsharif.repository.ExamRepository;
import ir.maktabsharif.utility.ValidationUtil;

import java.util.ArrayList;
import java.util.List;

public class ExamServiceImpl extends BaseServiceImpl<ExamSaveDTO, ExamUpdateDTO, ExamFindDTO, Exam, ExamRepository> implements ExamService {
    protected final CourseService courseService;
    protected final QuestionService questionService;

    public ExamServiceImpl(ExamRepository repository, CourseService courseService, QuestionService questionService) {
        super(repository);
        this.courseService = courseService;
        this.questionService = questionService;
    }

    @Override
    public ExamFindDTO createExam(Integer courseId, String title, String description, int durationMinutes) {
        Course course = courseService.mapFindDTOToEntity(courseService.findById(courseId));
        Exam exam = new Exam(title, description, durationMinutes, course);
        boolean validate = ValidationUtil.validate(mapEntityToSaveDTO(exam));
        if (validate) {
            save(mapEntityToSaveDTO(exam));
        }
        throw new NoExamCreatedException();
    }

    @Override
    public ExamFindDTO updateExam(Integer examId, String newTitle, String newDescription, int newDurationMinutes) {
        Exam exam = mapFindDTOToEntity(findById(examId));

        exam.setTitle(newTitle);
        exam.setDescription(newDescription);
        exam.setDurationMinutes(newDurationMinutes);
        return update(mapEntityToUpdateDTO(exam));
    }

    @Override
    public void addQuestionToExam(Integer examId, Integer questionId) {
        Exam exam = mapFindDTOToEntity(findById(examId));

        Question question = questionService.mapFindDTOToEntity(questionService.findById(questionId));
        exam.getQuestions().add(question);
        update(mapEntityToUpdateDTO(exam));
    }

    @Override
    public Exam mapSaveDTOToEntity(ExamSaveDTO examSaveDTO) {
        Course course = new Course(
                examSaveDTO.getCourse().getTitle(),
                examSaveDTO.getCourse().getDescription(),
                examSaveDTO.getCourse().getStartDate(),
                examSaveDTO.getCourse().getEndDate()
        );
        List<Question> questions = null;
        if (examSaveDTO.getQuestions() != null) {
            questions = examSaveDTO.getQuestions().stream()
                    .map(questionDTO -> new Question(
                            questionDTO.getId(),
                            questionDTO.getText(),
                            questionDTO.getDefaultScore(),
                            new Exam(questionDTO.getExam().getId(), questionDTO.getExam().getTitle(), questionDTO.getExam().getExamDate()),
                            new User(
                                    questionDTO.getCreator().getId(),
                                    questionDTO.getCreator().getFirstName(),
                                    questionDTO.getCreator().getLastName(),
                                    questionDTO.getCreator().getUsername(),
                                    questionDTO.getCreator().getPassword(),
                                    questionDTO.getCreator().getRole()
                            ),
                            course,
                            questionDTO.getQuestionType()
                    ))
                    .toList();
        }
        return new Exam(
                examSaveDTO.getTitle(),
                examSaveDTO.getDescription(),
                examSaveDTO.getExamDate(),
                examSaveDTO.getDurationHours(),
                examSaveDTO.getDurationMinutes(),
                course,
                questions
        );
    }

    @Override
    public Exam mapUpdateDTOToEntity(ExamUpdateDTO examUpdateDTO) {
        Course course = new Course(
                examUpdateDTO.getCourse().getTitle(),
                examUpdateDTO.getCourse().getDescription(),
                examUpdateDTO.getCourse().getStartDate(),
                examUpdateDTO.getCourse().getEndDate()
        );
        List<Question> questions = null;
        if (examUpdateDTO.getQuestions() != null) {
            questions = examUpdateDTO.getQuestions().stream()
                    .map(questionDTO -> new Question(
                            questionDTO.getId(),
                            questionDTO.getText(),
                            questionDTO.getDefaultScore(),
                            new Exam(questionDTO.getExam().getId(), questionDTO.getExam().getTitle(), questionDTO.getExam().getExamDate()),
                            new User(
                                    questionDTO.getCreator().getId(),
                                    questionDTO.getCreator().getFirstName(),
                                    questionDTO.getCreator().getLastName(),
                                    questionDTO.getCreator().getUsername(),
                                    questionDTO.getCreator().getPassword(),
                                    questionDTO.getCreator().getRole()
                            ),
                            course,
                            questionDTO.getQuestionType()
                    ))
                    .toList();
        }
        return new Exam(
                examUpdateDTO.getId(),
                examUpdateDTO.getTitle(),
                examUpdateDTO.getDescription(),
                examUpdateDTO.getExamDate(),
                examUpdateDTO.getDurationHours(),
                examUpdateDTO.getDurationMinutes(),
                course,
                questions
        );
    }


    @Override
    public ExamFindDTO mapEntityToFindDTO(Exam exam) {
        return new ExamFindDTO(exam.getId(), exam.getTitle(), exam.getDescription(), exam.getExamDate(), exam.getDurationHours(), exam.getDurationMinutes(), exam.getCourse(), exam.getQuestions());
    }

    @Override
    public Exam mapFindDTOToEntity(ExamFindDTO examFindDTO) {
        return new Exam(examFindDTO.getTitle(), examFindDTO.getDescription(), examFindDTO.getExamDate(), examFindDTO.getDurationHours(), examFindDTO.getDurationMinutes(), examFindDTO.getCourse(), examFindDTO.getQuestions());
    }

    @Override
    public ExamSaveDTO mapEntityToSaveDTO(Exam exam) {
        CourseDTO courseDTO = new CourseDTO(
                exam.getCourse().getId(),
                exam.getCourse().getTitle(),
                exam.getCourse().getDescription(),
                exam.getCourse().getStartDate(),
                exam.getCourse().getEndDate()
        );
        List<QuestionDTO> questionDTOs = null;
        if (exam.getQuestions() != null) {
            questionDTOs = exam.getQuestions().stream()
                    .map(question -> new QuestionDTO(
                            question.getId(),
                            question.getText(),
                            question.getDefaultScore(),
                            new ExamDTO(question.getExam().getId(), question.getExam().getTitle(), question.getExam().getDescription(), question.getExam().getExamDate(), question.getExam().getDurationHours(), question.getExam().getDurationMinutes()),
                            question.getQuestionType(),
                            new UserDTO(
                                    question.getCreator().getId(),
                                    question.getCreator().getFirstName(),
                                    question.getCreator().getLastName(),
                                    question.getCreator().getUsername(),
                                    question.getCreator().getPassword(),
                                    question.getCreator().getRole(),
                                    question.getCreator().getStatus()
                            ),
                            courseDTO
                    ))
                    .toList();
        }
        return new ExamSaveDTO(
                exam.getTitle(),
                exam.getDescription(),
                exam.getExamDate(),
                exam.getDurationHours(),
                exam.getDurationMinutes(),
                courseDTO,
                questionDTOs
        );
    }

    @Override
    public ExamUpdateDTO mapEntityToUpdateDTO(Exam exam) {
        CourseDTO courseDTO = new CourseDTO(
                exam.getCourse().getId(),
                exam.getCourse().getTitle(),
                exam.getCourse().getDescription(),
                exam.getCourse().getStartDate(),
                exam.getCourse().getEndDate()
        );
        List<QuestionDTO> questionDTOs = null;
        if (exam.getQuestions() != null) {
            questionDTOs = exam.getQuestions().stream()
                    .map(question -> new QuestionDTO(
                            question.getId(),
                            question.getText(),
                            question.getDefaultScore(),
                            new ExamDTO(question.getExam().getId(), question.getExam().getTitle(), question.getExam().getDescription(), question.getExam().getExamDate(), question.getExam().getDurationHours(), question.getExam().getDurationMinutes()),
                            question.getQuestionType(),
                            new UserDTO(
                                    question.getCreator().getId(),
                                    question.getCreator().getFirstName(),
                                    question.getCreator().getLastName(),
                                    question.getCreator().getUsername(),
                                    question.getCreator().getPassword(),
                                    question.getCreator().getRole(),
                                    question.getCreator().getStatus()
                            ),
                            courseDTO
                    ))
                    .toList();
        }
        return new ExamUpdateDTO(
                exam.getId(),
                exam.getTitle(),
                exam.getDescription(),
                exam.getExamDate(),
                exam.getDurationHours(),
                exam.getDurationMinutes(),
                courseDTO,
                questionDTOs
        );
    }

    @Override
    public List<ExamFindDTO> findByCourse(Integer courseId) {
        Course course = courseService.mapFindDTOToEntity(courseService.findById(courseId));
        return repository.findByCourse(course);
    }

    @Override
    public List<Question> getQuestionsByExam(Integer examId) {
        Exam exam = mapFindDTOToEntity(findById(examId));
        return exam.getQuestions();
    }

    @Override
    public void removeQuestionFromExam(Integer examId, Integer questionId) {
        Exam exam = mapFindDTOToEntity(findById(examId));

        Question question = questionService.mapFindDTOToEntity(questionService.findById(questionId));

        exam.getQuestions().remove(question);
        update(mapEntityToUpdateDTO(exam));
    }

    @Override
    public int calculateTotalExamScore(Integer examId) {
        Exam exam = mapFindDTOToEntity(findById(examId));
        if (exam.getQuestions() != null) {
            return exam.getQuestions().stream()
                    .mapToInt(Question::getDefaultScore)
                    .sum();
        }
        throw new NoQuestionFoundException();
    }

    @Override
    public List<ExamFindDTO> getExamsByStudent(Integer studentId) {
        List<CourseFindDTO> courses = courseService.getStudentCourses(studentId);
        List<Course> courseList = new ArrayList<>();
        for (CourseFindDTO courseFindDTO : courses) {
            courseList.add(courseService.mapFindDTOToEntity(courseFindDTO));
        }
        List<ExamFindDTO> exams = new ArrayList<>();
        for (Course course : courseList) {
            exams.addAll(repository.findByCourse(course));
        }
        return exams;
    }

    @Override
    public List<Exam> getActiveExamsForStudent(Student student) {
        return repository.getActiveExamsForStudent(student);
    }
}
