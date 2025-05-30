package ir.maktabsharif.service;

import ir.maktabsharif.base.service.BaseService;
import ir.maktabsharif.dto.UserFindDTO;
import ir.maktabsharif.dto.UserSaveDTO;
import ir.maktabsharif.dto.UserUpdateDTO;
import ir.maktabsharif.model.User;
import ir.maktabsharif.model.enums.Role;

import java.util.List;
import java.util.Optional;

public interface UserService extends BaseService<UserSaveDTO, UserUpdateDTO, UserFindDTO> {

    List<UserFindDTO> findUserByNameAndRole(String firstName, String lastName, String role);

    void approveUser(Integer userId);

    UserUpdateDTO mapEntityToUpdateDTO(User user);

    List<UserFindDTO> getPendingUsers();

    User mapFindDTOToEntity(UserFindDTO userFindDTO);

    User login(String username, String password);

    boolean existsByUsername(String username);
}
