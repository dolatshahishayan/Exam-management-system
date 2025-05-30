package ir.maktabsharif.base.repository;

import ir.maktabsharif.base.model.BaseEntity;
import jakarta.persistence.EntityManager;

import java.util.List;
import java.util.Optional;

public abstract class CrudRepositoryImpl <T extends BaseEntity> implements CrudRepository<T> {
    protected final EntityManager em;

    public CrudRepositoryImpl(EntityManager em) {
        this.em = em;
    }

    @Override
    public T save(T t) {
        em.persist(t);
        return t;
    }

    @Override
    public T update(T t) {
        t = em.merge(t);
        return t;
    }

    @Override
    public void delete(T t) {
        em.remove(t);
    }

    @Override
    public Optional<T> findById(Integer id) {
        return Optional.ofNullable(em.find(getEntityClass(), id));
    }

    @Override
    public List<T> findAll() {
        return em.createQuery(
                "from " + getEntityClass().getSimpleName(),
                getEntityClass()
        ).getResultList();
    }

    public abstract Class<T> getEntityClass();

    public void beginTransaction() {
        em.getTransaction().begin();
    }

    public void commitTransaction() {
        em.getTransaction().commit();
    }
}
