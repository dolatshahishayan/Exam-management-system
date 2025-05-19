package ir.maktabsharif.repository;

import ir.maktabsharif.base.repository.CrudRepositoryImpl;
import ir.maktabsharif.model.User;
import jakarta.persistence.EntityManager;

public class UserRepositoryImpl extends CrudRepositoryImpl<User> implements UserRepository {
    public UserRepositoryImpl(EntityManager em) {
        super(em);
    }

    @Override
    public Class<User> getEntityClass() {
        return User.class;
    }
}
