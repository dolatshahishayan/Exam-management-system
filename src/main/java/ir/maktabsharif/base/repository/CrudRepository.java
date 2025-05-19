package ir.maktabsharif.base.repository;

import ir.maktabsharif.base.model.BaseEntity;

import java.util.List;
import java.util.Optional;

public interface CrudRepository<T extends BaseEntity> {
    void save(T t);
    T update(T t);
    void delete(T t);
    Optional<T> findById(Integer id);
    List<T> findAll();
    void beginTransaction();
    void commitTransaction();
}
