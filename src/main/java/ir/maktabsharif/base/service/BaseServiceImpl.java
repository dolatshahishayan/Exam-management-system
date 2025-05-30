package ir.maktabsharif.base.service;

import ir.maktabsharif.base.model.BaseEntity;
import ir.maktabsharif.base.repository.CrudRepository;
import ir.maktabsharif.exceptions.NoElementFoundException;

import java.util.Optional;

public abstract class BaseServiceImpl<T, U, V, W extends BaseEntity, R extends CrudRepository<W>> implements BaseService<T, U, V> {
    public final R repository;

    public BaseServiceImpl(R repository) {
        this.repository = repository;
    }

    @Override
    public V save(T t) {
        repository.beginTransaction();
        W w = mapSaveDTOToEntity(t);
        repository.save(w);
        repository.commitTransaction();
        return mapEntityToFindDTO(w);
    }

    @Override
    public V update(U u) {
        repository.beginTransaction();
        W w = mapUpdateDTOToEntity(u);
        W update = repository.update(w);
        repository.commitTransaction();
        return mapEntityToFindDTO(update);
    }

    @Override
    public void delete(Integer id) {
        repository.beginTransaction();
        V byId = findById(id);
        repository.delete(mapFindDTOToEntity(byId));
        repository.commitTransaction();
    }

    @Override
    public V findById(Integer id) {
        Optional<W> byId = repository.findById(id);
        if (byId.isPresent()) {
            return mapEntityToFindDTO(byId.get());
        }
        throw new NoElementFoundException();
    }


    public abstract W mapSaveDTOToEntity(T t);

    public abstract W mapUpdateDTOToEntity(U u);

    public abstract V mapEntityToFindDTO(W w);

    public abstract W mapFindDTOToEntity(V v);

    public abstract T mapEntityToSaveDTO(W w);

    public abstract U mapEntityToUpdateDTO(W w);


}
