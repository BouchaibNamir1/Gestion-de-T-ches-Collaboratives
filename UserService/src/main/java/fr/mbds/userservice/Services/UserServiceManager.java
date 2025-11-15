package fr.mbds.userservice.Services;

import fr.mbds.userservice.Dtos.UserDTO;
import fr.mbds.userservice.Dtos.UserResponseDTO;

import java.util.List;

public interface UserServiceManager {

    UserResponseDTO createUser(UserDTO userDTO);

    List<UserResponseDTO> getAllUsers();

    UserResponseDTO getUserById(Long id);

    void deleteUser(Long id);
}
