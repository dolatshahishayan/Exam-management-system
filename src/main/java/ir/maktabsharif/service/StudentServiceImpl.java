package ir.maktabsharif.service;

import ir.maktabsharif.base.service.BaseServiceImpl;
import ir.maktabsharif.dto.*;
import ir.maktabsharif.exceptions.NoStudentCreatedException;
import ir.maktabsharif.exceptions.NoStudentFoundException;
import ir.maktabsharif.exceptions.UserExistsException;
import ir.maktabsharif.model.*;
import ir.maktabsharif.model.enums.QuestionType;
import ir.maktabsharif.model.enums.Status;
import ir.maktabsharif.model.records.ResultES;
import ir.maktabsharif.repository.StudentRepository;
import ir.maktabsharif.utility.ValidationUtil;

import java.util.List;
import java.util.Map;

public class StudentServiceImpl extends BaseServiceImpl<StudentSaveDTO, StudentUpdateDTO, StudentFindDTO, Student, StudentRepository> implements StudentService {
    protected final ExamService examService;
    protected final UserService userService;

    public StudentServiceImpl(StudentRepository repository, ExamService examService, UserService userService) {
        super(repository);
        this.examService = examService;
        this.userService = userService;
    }

    @Override
    public void register(StudentSaveDTO studentSaveDTO) {
        Student student = mapSaveDTOToEntity(studentSaveDTO);
        if (userService.existsByUsername(student.getUsername())) {
            throw new UserExistsException();
        }
        student.setStatus(Status.PENDING);
        boolean validate = ValidationUtil.validate(mapEntityToSaveDTO(student));
        if (validate) {
            save(mapEntityToSaveDTO(student));
            return;
        }
        throw new NoStudentCreatedException();
    }

    @Override
    public void gradeExam(Integer examId, Integer studentId, Map<Integer, Integer> manualScores) {
        Exam exam = examService.mapFindDTOToEntity(examService.findById(examId));
        Student student = repository.findById(studentId).orElseThrow(NoStudentFoundException::new);

        double totalScore = 0;
        for (Question question : exam.getQuestions()) {
            if (question.getQuestionType().equals(QuestionType.MultipleChoice)) {
                totalScore += question.getDefaultScore();
            } else {
                totalScore += manualScores.getOrDefault(question.getId(), 0);
            }
        }

        student.recordExamScore(exam, totalScore);
        update(mapEntityToUpdateDTO(student));
    }

    @Override
    public Student mapSaveDTOToEntity(StudentSaveDTO studentSaveDTO) {
        return new Student(studentSaveDTO.getFirstName(), studentSaveDTO.getLastName(), studentSaveDTO.getUsername(), studentSaveDTO.getPassword(), studentSaveDTO.getRole(), studentSaveDTO.getStatus());
    }

    @Override
    public Student mapUpdateDTOToEntity(StudentUpdateDTO studentUpdateDTO) {
        List<ExamResult> examResults = null;
        if (studentUpdateDTO.getExamResults() != null) {
            examResults = studentUpdateDTO.getExamResults().stream()
                    .map(examResultDTO -> new ExamResult(
                            new Student(examResultDTO.getStudent().getId(), examResultDTO.getStudent().getFirstName(), examResultDTO.getStudent().getLastName(), examResultDTO.getStudent().getUsername()),
                            new Exam(examResultDTO.getExam().getId(), examResultDTO.getExam().getTitle(), examResultDTO.getExam().getExamDate()),
                            examResultDTO.getScore(),
                            examResultDTO.isFinalized(),
                            examResultDTO.getStudentAnswers()
                    ))
                    .toList();
        }
        List<StudentCourseEnrollment> enrollments = null;
        if (studentUpdateDTO.getStudentCourseEnrollments() != null) {
            enrollments = studentUpdateDTO.getStudentCourseEnrollments().stream()
                    .map(enrollmentDTO -> new StudentCourseEnrollment(
                            new Student(enrollmentDTO.getStudent().getId(), enrollmentDTO.getStudent().getFirstName(), enrollmentDTO.getStudent().getLastName(), enrollmentDTO.getStudent().getUsername()),
                            new Course(enrollmentDTO.getCourse().getId(), enrollmentDTO.getCourse().getTitle(), enrollmentDTO.getCourse().getDescription(), enrollmentDTO.getCourse().getStartDate(), enrollmentDTO.getCourse().getEndDate())
                    ))
                    .toList();
        }
        return new Student(
                studentUpdateDTO.getFirstName(),
                studentUpdateDTO.getLastName(),
                studentUpdateDTO.getUsername(),
                studentUpdateDTO.getPassword(),
                studentUpdateDTO.getRole(),
                studentUpdateDTO.getStatus(),
                enrollments,
                examResults
        );
    }

    @Override
    public StudentFindDTO mapEntityToFindDTO(Student student) {
        ResultES resultEs = getResult(student);

        return new StudentFindDTO(
                student.getId(),
                student.getFirstName(),
                student.getLastName(),
                student.getUsername(),
                student.getPassword(),
                student.getRole(),
                student.getStatus(),
                resultEs.examResults(),
                resultEs.enrollments(),
                student.getActiveExam()
        );
    }

    private static ResultES getResult(Student student) {
        List<ExamResultDTO> examResults = null;
        if (student.getExamResults() != null) {
            examResults = student.getExamResults().stream()
                    .map(examResult -> new ExamResultDTO(
                            examResult.getId(),
                            new StudentDTO(examResult.getStudent().getId(), examResult.getStudent().getFirstName(), examResult.getStudent().getLastName(), examResult.getStudent().getUsername()),
                            new ExamDTO(examResult.getExam().getId(), examResult.getExam().getTitle(), examResult.getExam().getDescription(), examResult.getExam().getExamDate(), examResult.getExam().getDurationHours(), examResult.getExam().getDurationMinutes()),
                            examResult.getScore(),
                            examResult.isFinalized(),
                            examResult.getStudentAnswers()
                    ))
                    .toList();
        }
        List<StudentCourseEnrollmentDTO> enrollments = null;
        if (student.getStudentCourseEnrollments() != null) {
            enrollments = student.getStudentCourseEnrollments().stream()
                    .map(enrollment -> new StudentCourseEnrollmentDTO(
                            enrollment.getId(),
                            new StudentDTO(enrollment.getStudent().getId(), enrollment.getStudent().getFirstName(), enrollment.getStudent().getLastName(), enrollment.getStudent().getUsername()),
                            new CourseDTO(enrollment.getCourse().getId(), enrollment.getCourse().getTitle(), enrollment.getCourse().getDescription(), enrollment.getCourse().getStartDate(), enrollment.getCourse().getEndDate())
                    ))
                    .toList();
        }
        return new ResultES(examResults, enrollments);
    }

    @Override
    public Student mapFindDTOToEntity(StudentFindDTO studentFindDTO) {
        List<ExamResult> examResults=null;
        if (studentFindDTO.getExamResults()!=null) {
            examResults = studentFindDTO.getExamResults().stream()
                    .map(examResultDTO -> new ExamResult(
                            examResultDTO.getId(),
                            new Student(examResultDTO.getStudent().getId(), examResultDTO.getStudent().getFirstName(), examResultDTO.getStudent().getLastName(), examResultDTO.getStudent().getUsername()),
                            new Exam(examResultDTO.getExam().getId(), examResultDTO.getExam().getTitle(), examResultDTO.getExam().getExamDate()),
                            examResultDTO.getScore(),
                            examResultDTO.isFinalized()
                    ))
                    .toList();
        }
        List<StudentCourseEnrollment> enrollments = studentFindDTO.getStudentCourseEnrollments().stream()
                .map(enrollmentDTO -> new StudentCourseEnrollment(
                        new Student(enrollmentDTO.getStudent().getId(), enrollmentDTO.getStudent().getFirstName(), enrollmentDTO.getStudent().getLastName(), enrollmentDTO.getStudent().getUsername()),
                        new Course(enrollmentDTO.getCourse().getId(), enrollmentDTO.getCourse().getTitle(), enrollmentDTO.getCourse().getDescription(), enrollmentDTO.getCourse().getStartDate(), enrollmentDTO.getCourse().getEndDate())
                ))
                .toList();

        return new Student(
                studentFindDTO.getFirstName(),
                studentFindDTO.getLastName(),
                studentFindDTO.getUsername(),
                studentFindDTO.getPassword(),
                studentFindDTO.getRole(),
                studentFindDTO.getStatus(),
                enrollments,
                examResults
        );
    }

    @Override
    public StudentSaveDTO mapEntityToSaveDTO(Student student) {
        return new StudentSaveDTO(student.getFirstName(), student.getLastName(), student.getUsername(), student.getPassword(), student.getRole(), student.getStatus());
    }

    @Override
    public StudentUpdateDTO mapEntityToUpdateDTO(Student student) {
        ResultES resultES = getResult(student);

        return new StudentUpdateDTO(
                student.getId(),
                student.getFirstName(),
                student.getLastName(),
                student.getUsername(),
                student.getPassword(),
                student.getRole(),
                student.getStatus(),
                resultES.examResults(),
                resultES.enrollments(),
                student.getActiveExam()
        );
    }


}
