package se.digg.service;

import se.digg.models.ListUserDTO;
import se.digg.models.Pagination;
import se.digg.models.UserDTO;

public interface UserService {
    Long createUser(UserDTO userDTO);
    UserDTO getUser(Long id);
    Pagination<ListUserDTO> listUsers(int page, int size);
    Long deleteUser(Long id);
    Long updateUser(Long id, UserDTO userDTO);
    Long generateUsers(Long count);
}
