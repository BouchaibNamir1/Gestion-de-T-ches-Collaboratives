package fr.mbds.userservice.Controllers;

import org.springframework.web.bind.annotation.*;
import fr.mbds.userservice.Dtos.UserDTO;
import fr.mbds.userservice.Dtos.UserResponseDTO;
import fr.mbds.userservice.Services.UserServiceManager;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserServiceController {

    private final UserServiceManager userServiceManager;



    // GET /api/users
    @GetMapping
    public List<UserResponseDTO> getAllUsers() {
        return userServiceManager.getAllUsers();
    }

    // POST /api/users
    @PostMapping
    public UserResponseDTO createUser(@RequestBody UserDTO userDTO) {
        return userServiceManager.createUser(userDTO);
    }

    // GET /api/users/{id}
    @GetMapping("/{id}")
    public UserResponseDTO getUserById(@PathVariable Long id) {
        return userServiceManager.getUserById(id);
    }

    // DELETE /api/users/{id}
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        userServiceManager.deleteUser(id);
    }
}