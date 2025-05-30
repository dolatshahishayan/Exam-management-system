package ir.maktabsharif.service;

import ir.maktabsharif.base.service.BaseServiceImpl;
import ir.maktabsharif.dto.UserFindDTO;
import ir.maktabsharif.dto.UserSaveDTO;
import ir.maktabsharif.dto.UserUpdateDTO;
import ir.maktabsharif.exceptions.NoUserFoundException;
import ir.maktabsharif.model.User;
import ir.maktabsharif.model.enums.Status;
import ir.maktabsharif.repository.UserRepository;

import java.util.List;

public class UserServiceImpl extends BaseServiceImpl<UserSaveDTO, UserUpdateDTO, UserFindDTO, User, UserRepository> implements UserService {

    public UserServiceImpl(UserRepository repository) {
        super(repository);
    }

    @Override
    public List<UserFindDTO> findUserByNameAndRole(String firstName, String lastName, String role) {
        return repository.findUserByNameAndRole(firstName, lastName, role);
    }

    @Override
    public void approveUser(Integer userId) {
        User user = mapFindDTOToEntity(findById(userId));
        user.setStatus(Status.APPROVED);
        update(mapEntityToUpdateDTO(user));
    }

    public User login(String username, String password) {
        User user = mapFindDTOToEntity(repository.findByUsernameAndPassword(username,password));
        if (user!=null) {
            return user;
        }
        throw new NoUserFoundException();
    }

    @Override
    public boolean existsByUsername(String username) {
        return repository.existsByUsername(username);
    }

    @Override
    public UserUpdateDTO mapEntityToUpdateDTO(User user) {
        return new UserUpdateDTO(user.getId(), user.getFirstName(), user.getLastName(),user.getUsername(),user.getPassword(), user.getRole(), user.getStatus());
    }

    @Override
    public List<UserFindDTO> getPendingUsers() {
        return repository.getPendingUsers();
    }


    @Override
    public User mapSaveDTOToEntity(UserSaveDTO userSaveDTO) {
        return new User(userSaveDTO.getFirstName(), userSaveDTO.getLastName(),userSaveDTO.getUsername(),userSaveDTO.getPassword(), userSaveDTO.getRole(), userSaveDTO.getStatus());
    }

    @Override
    public User mapUpdateDTOToEntity(UserUpdateDTO userUpdateDTO) {
        return new User(userUpdateDTO.getFirstName(), userUpdateDTO.getLastName(),userUpdateDTO.getUsername(),userUpdateDTO.getPassword(), userUpdateDTO.getRole(), userUpdateDTO.getStatus());
    }

    @Override
    public UserFindDTO mapEntityToFindDTO(User user) {
        return new UserFindDTO(user.getId(), user.getFirstName(), user.getLastName(),user.getUsername(),user.getPassword(), user.getRole(), user.getStatus());
    }

    @Override
    public User mapFindDTOToEntity(UserFindDTO userFindDTO) {
        return new User(userFindDTO.getFirstName(), userFindDTO.getLastName(),userFindDTO.getUsername(),userFindDTO.getPassword(), userFindDTO.getRole(), userFindDTO.getStatus());
    }

    @Override
    public UserSaveDTO mapEntityToSaveDTO(User user) {
        return new UserSaveDTO(user.getFirstName(), user.getLastName(),user.getUsername(),user.getPassword(), user.getRole(), user.getStatus());
    }
}
