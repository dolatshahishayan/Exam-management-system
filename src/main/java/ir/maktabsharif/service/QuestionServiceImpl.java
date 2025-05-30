package ir.maktabsharif.service;

import ir.maktabsharif.base.service.BaseServiceImpl;
import ir.maktabsharif.dto.*;
import ir.maktabsharif.exceptions.NoQuestionCreatedException;
import ir.maktabsharif.exceptions.NoQuestionFoundException;
import ir.maktabsharif.model.*;
import ir.maktabsharif.model.enums.QuestionType;
import ir.maktabsharif.model.records.ResultEUC;
import ir.maktabsharif.repository.QuestionRepository;
import ir.maktabsharif.utility.ValidationUtil;

import java.util.List;

public class QuestionServiceImpl extends BaseServiceImpl<QuestionSaveDTO, QuestionUpdateDTO, QuestionFindDTO, Question, QuestionRepository> implements QuestionService {
    protected final UserService userService;
    protected final ExamService examService;
    protected final CourseService courseService;

    public QuestionServiceImpl(QuestionRepository repository, UserService userService, ExamService examService, CourseService courseService) {
        super(repository);
        this.userService = userService;
        this.examService = examService;
        this.courseService = courseService;
    }

    @Override
    public List<QuestionFindDTO> findQuestionByCourse(Course course) {
        return repository.findByCourse(course);
    }

    @Override
    public void setDefaultScoreForQuestion(Integer examId, Integer questionId, int score) {
        Exam exam = examService.mapFindDTOToEntity(examService.findById(examId));
        Question question = new Question();
        if (exam.getQuestions()!=null) {
            question = exam.getQuestions().stream()
                    .filter(q -> q.getId().equals(questionId))
                    .findFirst()
                    .orElseThrow(NoQuestionFoundException::new);
        }
        question.setDefaultScore(score);
        update(mapEntityToUpdateDTO(question));
    }

    @Override
    public List<QuestionFindDTO> getQuestionBank(Integer teacherId) {
        User teacher = userService.mapFindDTOToEntity(userService.findById(teacherId));
        return repository.findByCreator(teacher);
    }

    @Override
    public void createQuestion(Integer teacherId, String text, QuestionType type, List<String> options, int correctOptionIndex) {
        User teacher = userService.mapFindDTOToEntity(userService.findById(teacherId));

        Question question;
        if (type == QuestionType.MultipleChoice) {
            question = new MultipleChoiceQuestion(text, teacher, options, correctOptionIndex);
        } else {
            question = new EssayQuestion(text, teacher);
        }
        boolean validate = ValidationUtil.validate(mapEntityToSaveDTO(question));
        if (validate){
            save(mapEntityToSaveDTO(question));
        }
        throw new NoQuestionCreatedException();
    }

    @Override
    public void updateQuestion(Integer questionId, String newTitle, String newText, List<String> newOptions, int correctOptionIndex) {
        Question question = repository.findById(questionId)
                .orElseThrow(NoQuestionFoundException::new);

        question.setText(newTitle);
        question.setText(newText);

        if (question instanceof MultipleChoiceQuestion mcq) {
            mcq.setOptions(newOptions);
            mcq.setCorrectOptionIndex(correctOptionIndex);
        }

        update(mapEntityToUpdateDTO(question));
    }

    @Override
    public Question mapSaveDTOToEntity(QuestionSaveDTO questionSaveDTO) {
        Exam exam = new Exam(
                questionSaveDTO.getExam().getId(),
                questionSaveDTO.getExam().getTitle(),
                questionSaveDTO.getExam().getDescription(),
                questionSaveDTO.getExam().getExamDate(),
                questionSaveDTO.getExam().getDurationHours(),
                questionSaveDTO.getExam().getDurationMinutes()
        );

        User creator = new User(
                questionSaveDTO.getCreator().getId(),
                questionSaveDTO.getCreator().getFirstName(),
                questionSaveDTO.getCreator().getLastName(),
                questionSaveDTO.getCreator().getUsername(),
                questionSaveDTO.getCreator().getPassword(),
                questionSaveDTO.getCreator().getRole()
        );

        Course course = new Course(
                questionSaveDTO.getCourse().getId(),
                questionSaveDTO.getCourse().getTitle(),
                questionSaveDTO.getCourse().getDescription(),
                questionSaveDTO.getCourse().getStartDate(),
                questionSaveDTO.getCourse().getEndDate()
        );

        return new Question(
                questionSaveDTO.getText(),
                questionSaveDTO.getDefaultScore(),
                exam,
                questionSaveDTO.getQuestionType(),
                creator,
                course
        );
    }

    @Override
    public Question mapUpdateDTOToEntity(QuestionUpdateDTO questionUpdateDTO) {
        Exam exam = new Exam(
                questionUpdateDTO.getExam().getId(),
                questionUpdateDTO.getExam().getTitle(),
                questionUpdateDTO.getExam().getExamDate()
        );

        User creator = new User(
                questionUpdateDTO.getCreator().getId(),
                questionUpdateDTO.getCreator().getFirstName(),
                questionUpdateDTO.getCreator().getLastName(),
                questionUpdateDTO.getCreator().getUsername(),
                questionUpdateDTO.getCreator().getPassword(),
                questionUpdateDTO.getCreator().getRole()
        );

        Course course = new Course(
                questionUpdateDTO.getCourse().getId(),
                questionUpdateDTO.getCourse().getTitle(),
                questionUpdateDTO.getCourse().getDescription(),
                questionUpdateDTO.getCourse().getStartDate(),
                questionUpdateDTO.getCourse().getEndDate()
        );

        return new Question(
                questionUpdateDTO.getText(),
                questionUpdateDTO.getDefaultScore(),
                exam,
                questionUpdateDTO.getQuestionType(),
                creator,
                course
        );
    }

    @Override
    public QuestionFindDTO mapEntityToFindDTO(Question question) {
        return new QuestionFindDTO(question.getId(), question.getText(), question.getDefaultScore(), question.getExam(), question.getQuestionType(), question.getCreator(), question.getCourse());
    }

    @Override
    public Question mapFindDTOToEntity(QuestionFindDTO questionFindDTO) {
        return new Question(questionFindDTO.getText(), questionFindDTO.getDefaultScore(), questionFindDTO.getExam(), questionFindDTO.getQuestionType(), questionFindDTO.getCreator(), questionFindDTO.getCourse());
    }

    @Override
    public QuestionSaveDTO mapEntityToSaveDTO(Question question) {
        ResultEUC resultEUC = getResult(question);

        return new QuestionSaveDTO(
                question.getText(),
                question.getDefaultScore(),
                resultEUC.examDTO(),
                question.getQuestionType(),
                resultEUC.creatorDTO(),
                resultEUC.courseDTO()
        );
    }

    private static ResultEUC getResult(Question question) {
        ExamDTO examDTO = new ExamDTO(
                question.getExam().getId(),
                question.getExam().getTitle(),
                question.getExam().getDescription(),
                question.getExam().getExamDate(),
                question.getExam().getDurationHours(),
                question.getExam().getDurationMinutes()
        );

        UserDTO creatorDTO = new UserDTO(
                question.getCreator().getId(),
                question.getCreator().getFirstName(),
                question.getCreator().getLastName(),
                question.getCreator().getUsername(),
                question.getCreator().getPassword(),
                question.getCreator().getRole(),
                question.getCreator().getStatus()
        );

        CourseDTO courseDTO = new CourseDTO(
                question.getCourse().getId(),
                question.getCourse().getTitle(),
                question.getCourse().getDescription(),
                question.getCourse().getStartDate(),
                question.getCourse().getEndDate()
        );
        return new ResultEUC(examDTO, creatorDTO, courseDTO);
    }

    @Override
    public QuestionUpdateDTO mapEntityToUpdateDTO(Question question) {
        ResultEUC resultEUC = getResult(question);

        return new QuestionUpdateDTO(
                question.getId(),
                question.getText(),
                question.getDefaultScore(),
                resultEUC.examDTO(),
                question.getQuestionType(),
                resultEUC.creatorDTO(),
                resultEUC.courseDTO()
        );
    }

}
