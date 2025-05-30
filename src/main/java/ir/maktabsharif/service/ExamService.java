package ir.maktabsharif.service;

import ir.maktabsharif.base.service.BaseService;
import ir.maktabsharif.dto.ExamFindDTO;
import ir.maktabsharif.dto.ExamSaveDTO;
import ir.maktabsharif.dto.ExamUpdateDTO;
import ir.maktabsharif.dto.QuestionSaveDTO;
import ir.maktabsharif.model.Course;
import ir.maktabsharif.model.Exam;
import ir.maktabsharif.model.Question;
import ir.maktabsharif.model.Student;
import jakarta.persistence.criteria.CriteriaBuilder;

import java.util.List;

public interface ExamService extends BaseService<ExamSaveDTO, ExamUpdateDTO, ExamFindDTO> {
    ExamFindDTO createExam(Integer courseId, String title, String description, int durationMinutes);

    ExamFindDTO updateExam(Integer examId, String newTitle, String newDescription, int newDurationMinutes);

    void addQuestionToExam(Integer examId, Integer questionId);

    Exam mapFindDTOToEntity(ExamFindDTO examFindDTO);

    List<ExamFindDTO> findByCourse(Integer courseId);

    List<Question> getQuestionsByExam(Integer examId);

    void removeQuestionFromExam(Integer examId, Integer questionId);

    int calculateTotalExamScore(Integer examId);

    List<ExamFindDTO> getExamsByStudent(Integer studentId);

    List<Exam> getActiveExamsForStudent(Student student);
}
