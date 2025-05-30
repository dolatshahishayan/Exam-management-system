package ir.maktabsharif.repository;

import ir.maktabsharif.base.repository.CrudRepositoryImpl;
import ir.maktabsharif.dto.*;
import ir.maktabsharif.model.Course;
import ir.maktabsharif.model.StudentCourseEnrollment;
import ir.maktabsharif.model.User;
import ir.maktabsharif.model.records.ResultTSQ;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Root;

import java.util.ArrayList;
import java.util.List;

public class CourseRepositoryImpl extends CrudRepositoryImpl<Course> implements CourseRepository {
    public CourseRepositoryImpl(EntityManager em) {
        super(em);
    }

    @Override
    public Class<Course> getEntityClass() {
        return Course.class;
    }

    public List<CourseFindDTO> findByTeacher(User teacher) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Course> query = cb.createQuery(Course.class);
        Root<Course> root = query.from(Course.class);

        query.select(root).where(cb.equal(root.get("teacher"), teacher));

        return getCourseFindDTOS(query);
    }

    @Override
    public List<CourseFindDTO> findByStudent(Integer studentId) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Course> query = cb.createQuery(Course.class);
        Root<Course> root = query.from(Course.class);
        Join<Course, StudentCourseEnrollment> enrollmentJoin = root.join("enrollments");

        query.select(root).where(cb.equal(enrollmentJoin.get("student").get("id"), studentId));

        return getCourseFindDTOS(query);
    }

    @Override
    public ResultTSQ getResult(Course course) {
        TeacherDTO teacherDTO = new TeacherDTO(
                course.getTeacher().getId(),
                course.getTeacher().getFirstName(),
                course.getTeacher().getLastName(),
                course.getTeacher().getUsername(),
                course.getTeacher().getPassword(),
                course.getTeacher().getRole(),
                course.getTeacher().getStatus()
        );
        List<StudentCourseEnrollmentDTO> enrollmentDTOs=null;
if (course.getEnrollments() != null) {

    enrollmentDTOs = course.getEnrollments().stream()
            .map(enrollment -> new StudentCourseEnrollmentDTO(
                    enrollment.getId(),
                    new StudentDTO(
                            enrollment.getStudent().getId(),
                            enrollment.getStudent().getFirstName(),
                            enrollment.getStudent().getLastName(),
                            enrollment.getStudent().getUsername()
                    ),
                    new CourseDTO(
                            course.getId(),
                            course.getTitle(),
                            course.getDescription(),
                            course.getStartDate(),
                            course.getEndDate()
                    )
            ))
            .toList();
}
        List<QuestionDTO> questionDTOs=null;
        if (course.getQuestions()!=null) {
    questionDTOs = course.getQuestions().stream()
            .map(question -> new QuestionDTO(
                    question.getId(),
                    question.getText(),
                    question.getDefaultScore(),
                    new ExamDTO(
                            question.getExam().getId(),
                            question.getExam().getTitle(),
                            question.getExam().getDescription(),
                            question.getExam().getExamDate(),
                            question.getExam().getDurationHours(),
                            question.getExam().getDurationMinutes()
                    ),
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
                    new CourseDTO(
                            course.getId(),
                            course.getTitle(),
                            course.getDescription(),
                            course.getStartDate(),
                            course.getEndDate()
                    )
            ))
            .toList();
}
        return new ResultTSQ(teacherDTO, enrollmentDTOs, questionDTOs);
    }


    private List<CourseFindDTO> getCourseFindDTOS(CriteriaQuery<Course> query) {
        List<Course> resultList = em.createQuery(query).getResultList();
        List<CourseFindDTO> dtos = new ArrayList<>();

        for (Course course : resultList) {

            dtos.add(new CourseFindDTO(course.getId(), course.getTitle(), course.getDescription(),
                    course.getStartDate(), course.getEndDate(), course.getTeacher(), course.getEnrollments(),course.getQuestions()));
        }
        return dtos;
    }

}
