package fr.mbds.userservice.Services;

import fr.mbds.userservice.Dtos.UserDTO;
import fr.mbds.userservice.Dtos.UserResponseDTO;
import fr.mbds.userservice.Entities.UserService;
import fr.mbds.userservice.Mappers.UserMapper;
import fr.mbds.userservice.Repository.UserServiceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceManagerImpl implements UserServiceManager {

    private final UserServiceRepository userServiceRepository;

    @Override
    public UserResponseDTO createUser(UserDTO userDTO) {
        UserService entity = UserMapper.toEntity(userDTO);
        UserService saved = userServiceRepository.save(entity);
        return UserMapper.toResponseDTO(saved);
    }

    @Override
    public List<UserResponseDTO> getAllUsers() {
        List<UserService> users = userServiceRepository.findAll();
        return UserMapper.toResponseDTOList(users);
    }

    @Override
    public UserResponseDTO getUserById(Long id) {
        return userServiceRepository.findById(id)
                .map(UserMapper::toResponseDTO)
                .orElse(null);
    }

    @Override
    public void deleteUser(Long id) {
        userServiceRepository.deleteById(id);
    }
}
