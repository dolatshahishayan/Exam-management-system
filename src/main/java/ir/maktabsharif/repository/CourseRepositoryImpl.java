package ir.maktabsharif.repository;

import ir.maktabsharif.base.repository.CrudRepositoryImpl;
import ir.maktabsharif.model.Course;
import jakarta.persistence.EntityManager;

public class CourseRepositoryImpl extends CrudRepositoryImpl<Course> implements CourseRepository {
    public CourseRepositoryImpl(EntityManager em) {
        super(em);
    }

    @Override
    public Class<Course> getEntityClass() {
        return Course.class;
    }
}
