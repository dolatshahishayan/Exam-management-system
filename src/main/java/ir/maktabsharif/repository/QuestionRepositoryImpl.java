package ir.maktabsharif.repository;

import ir.maktabsharif.base.repository.CrudRepositoryImpl;
import ir.maktabsharif.dto.QuestionFindDTO;
import ir.maktabsharif.model.Course;
import ir.maktabsharif.model.Exam;
import ir.maktabsharif.model.Question;
import ir.maktabsharif.model.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Root;

import java.util.ArrayList;
import java.util.List;

public class QuestionRepositoryImpl extends CrudRepositoryImpl<Question> implements QuestionRepository {
    public QuestionRepositoryImpl(EntityManager em) {
        super(em);
    }

    @Override
    public Class<Question> getEntityClass() {
        return Question.class;
    }

    @Override
    public List<QuestionFindDTO> findByCourse(Course course) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Question> query = cb.createQuery(Question.class);
        Root<Question> root = query.from(Question.class);
        Join<Question, Exam> examJoin=root.join("exam");
        query.select(root).where(cb.equal(examJoin.get("course"), course));

        return getQuestionFindDTOS(query);
    }

    @Override
    public List<QuestionFindDTO> findByCreator(User creator) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Question> query = cb.createQuery(Question.class);
        Root<Question> root = query.from(Question.class);

        query.select(root).where(cb.equal(root.get("creator"), creator));

        return getQuestionFindDTOS(query);
    }

    private List<QuestionFindDTO> getQuestionFindDTOS(CriteriaQuery<Question> query) {
        List<Question> resultList = em.createQuery(query).getResultList();
        List<QuestionFindDTO> questionFindDTOs = new ArrayList<>();

        for (Question question : resultList) {
            questionFindDTOs.add(new QuestionFindDTO(
                    question.getId(),
                    question.getText(),
                    question.getDefaultScore(),
                    question.getExam(),
                    question.getQuestionType(),
                    question.getCreator(),
                    question.getCourse()
            ));
        }
        return questionFindDTOs;
    }

}
