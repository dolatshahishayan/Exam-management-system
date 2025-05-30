package ir.maktabsharif.repository;

import ir.maktabsharif.base.repository.CrudRepository;
import ir.maktabsharif.dto.QuestionFindDTO;
import ir.maktabsharif.model.Course;
import ir.maktabsharif.model.Question;
import ir.maktabsharif.model.User;

import java.util.List;

public interface QuestionRepository extends CrudRepository<Question> {
    List<QuestionFindDTO> findByCourse(Course course);
    List<QuestionFindDTO> findByCreator(User creator);
}
