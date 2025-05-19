package ir.maktabsharif.repository;

import ir.maktabsharif.base.repository.CrudRepositoryImpl;
import ir.maktabsharif.model.Teacher;
import jakarta.persistence.EntityManager;

public class TeacherRepositoryImpl extends CrudRepositoryImpl<Teacher> implements TeacherRepository {
    public TeacherRepositoryImpl(EntityManager em) {
        super(em);
    }

    @Override
    public Class<Teacher> getEntityClass() {
        return Teacher.class;
    }
}
