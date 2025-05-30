package ir.maktabsharif.service;

import ir.maktabsharif.base.service.BaseService;
import ir.maktabsharif.dto.QuestionFindDTO;
import ir.maktabsharif.dto.QuestionSaveDTO;
import ir.maktabsharif.dto.QuestionUpdateDTO;
import ir.maktabsharif.model.Course;
import ir.maktabsharif.model.Question;
import ir.maktabsharif.model.User;
import ir.maktabsharif.model.enums.QuestionType;

import java.util.List;

public interface QuestionService extends BaseService<QuestionSaveDTO, QuestionUpdateDTO, QuestionFindDTO> {
    Question mapSaveDTOToEntity(QuestionSaveDTO saveDTO);
    Question mapFindDTOToEntity(QuestionFindDTO questionFindDTO);
    List<QuestionFindDTO> findQuestionByCourse(Course course);
    void setDefaultScoreForQuestion(Integer examId,Integer questionId,int score);
    List<QuestionFindDTO> getQuestionBank(Integer teacherId);
    void createQuestion(Integer teacherId,String text, QuestionType type, List<String> options, int correctOptionIndex);
    void updateQuestion(Integer questionId, String newTitle, String newText, List<String> newOptions, int correctOptionIndex);
}
