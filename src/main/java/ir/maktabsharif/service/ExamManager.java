package ir.maktabsharif.service;

import ir.maktabsharif.exceptions.NoActiveExamFoundException;
import ir.maktabsharif.exceptions.NoQuestionFoundException;
import ir.maktabsharif.exceptions.StudentAlreadyTakenExamException;
import ir.maktabsharif.model.Exam;
import ir.maktabsharif.model.ExamResult;
import ir.maktabsharif.model.Question;
import ir.maktabsharif.model.Student;

import java.util.*;

public class ExamManager {
    private final Map<Integer, Timer> activeTimers = new HashMap<>();
    private final ExamService examService;
    private final StudentService studentService;
    private final ExamResultService examResultService;

    public ExamManager(ExamService examService, StudentService studentService, ExamResultService examResultService) {
        this.examService = examService;
        this.studentService = studentService;
        this.examResultService = examResultService;
    }


    public void startExam(Integer examId, Integer studentId) {
        Exam exam = examService.mapFindDTOToEntity(examService.findById(examId));
        Student student =studentService.mapFindDTOToEntity(studentService.findById(studentId));

        if (student.hasTakenExam(exam)) {
            throw new StudentAlreadyTakenExamException();
        }

        student.setActiveExam(exam);
        studentService.update(studentService.mapEntityToUpdateDTO(student));

        startCountdownTimer(studentId, exam.getDurationMinutes());
    }

    private void startCountdownTimer(Integer studentId, int durationMinutes) {
        Timer timer = new Timer();
        activeTimers.put(studentId, timer);
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                endExam(studentId);
            }
        }, (long) durationMinutes * 60 * 1000);
    }

    public void saveStudentAnswer(Integer studentId, Integer questionId, String answer) {
        Student student = studentService.mapFindDTOToEntity(studentService.findById(studentId));
        Exam exam = student.getActiveExam();
        if (exam == null) {
            throw new NoActiveExamFoundException();
        }

        Question question = exam.getQuestions().stream()
                .filter(q -> q.getId().equals(questionId))
                .findFirst()
                .orElseThrow(NoQuestionFoundException::new);

        ExamResult result = examResultService.findOrCreateResult(student, exam);
        result.saveAnswer(student,exam,question, answer);
        examResultService.update(examResultService.mapEntityToUpdateDTO(result));
    }

    private void endExam(Integer studentId) {
        Student student = studentService.mapFindDTOToEntity(studentService.findById(studentId));
        student.setActiveExam(null);
        studentService.update(studentService.mapEntityToUpdateDTO(student));
        activeTimers.remove(studentId);
        System.out.println("Exam ended for student " + student.getUsername());
    }
    public List<Exam> getActiveExamsForStudent(Integer studentId) {
        Student student = studentService.mapFindDTOToEntity(studentService.findById(studentId));
        return examService.getActiveExamsForStudent(student);
    }
}
