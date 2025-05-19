package ir.maktabsharif.base.service;

import ir.maktabsharif.base.model.BaseEntity;

import java.util.List;
import java.util.Optional;

public interface BaseService<T,U,V,W> {
    void save(T t);
    V update(U t);
    void delete(Integer id);
    V findById(Integer id);
    List<V> findAll();
}
