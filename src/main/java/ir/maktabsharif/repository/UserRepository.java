package ir.maktabsharif.repository;

import ir.maktabsharif.base.repository.CrudRepository;
import ir.maktabsharif.dto.UserFindDTO;
import ir.maktabsharif.model.User;
import ir.maktabsharif.model.enums.Status;

import java.util.List;

public interface UserRepository extends CrudRepository<User> {
    List<UserFindDTO> findUserByNameAndRole(String firstName, String lastName, String role);
    List<UserFindDTO> getPendingUsers();
    UserFindDTO findByUsernameAndPassword(String username,String password);
    boolean existsByUsername(String username);
}
