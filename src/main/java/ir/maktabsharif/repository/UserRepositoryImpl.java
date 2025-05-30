package ir.maktabsharif.repository;

import ir.maktabsharif.base.repository.CrudRepositoryImpl;
import ir.maktabsharif.dto.UserFindDTO;
import ir.maktabsharif.model.User;
import ir.maktabsharif.model.enums.Status;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

import java.util.ArrayList;
import java.util.List;

public class UserRepositoryImpl extends CrudRepositoryImpl<User> implements UserRepository {
    public UserRepositoryImpl(EntityManager em) {
        super(em);
    }

    @Override
    public Class<User> getEntityClass() {
        return User.class;
    }

    @Override
    public List<UserFindDTO> findUserByNameAndRole(String firstName,String lastName, String role) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<User> query = cb.createQuery(User.class);
        Root<User> from = query.from(User.class);

        query.select(from)
                .where(cb.and(
                        cb.equal(from.get("firstName"), firstName),
                        cb.equal(from.get("lastName"), lastName),
                        cb.equal(from.get("role"), role)
                ));

        return getUserFindDTOS(query);
    }

    @Override
    public List<UserFindDTO> getPendingUsers() {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<User> query = cb.createQuery(User.class);
            Root<User> root = query.from(User.class);

            query.select(root).where(cb.equal(root.get("status"), Status.PENDING));

        return getUserFindDTOS(query);
    }

    @Override
    public UserFindDTO findByUsernameAndPassword(String username,String password) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<User> query = cb.createQuery(User.class);
        Root<User> root = query.from(User.class);

        query.select(root).where(cb.equal(root.get("username"), username),cb.equal(root.get("password"),password));

        return getUserFindDTOS(query).getFirst();
    }

    @Override
    public boolean existsByUsername(String username) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<User> query = cb.createQuery(User.class);
        Root<User> root = query.from(User.class);

        query.select(root).where(cb.equal(root.get("username"), username));

        List<User> results = em.createQuery(query).getResultList();
        return !results.isEmpty();
    }
    private List<UserFindDTO> getUserFindDTOS(CriteriaQuery<User> query) {
        List<User> users= em.createQuery(query).getResultList();
        List<UserFindDTO> dtos = new ArrayList<>();
        for (User user : users) {
            dtos.add(new UserFindDTO(user.getId(), user.getFirstName(), user.getLastName(),user.getUsername(),user.getPassword(), user.getRole(),user.getStatus()));
        }
        return dtos;
    }

}
