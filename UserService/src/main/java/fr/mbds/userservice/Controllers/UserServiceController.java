package fr.mbds.userservice.Controllers;

import fr.mbds.userservice.Entities.UserService;
import fr.mbds.userservice.Repository.UserServiceRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserServiceController {

    private final UserServiceRepository userServiceRepository;

    public UserServiceController(UserServiceRepository userServiceRepository) {
        this.userServiceRepository = userServiceRepository;
    }


    @GetMapping
    public List<UserService> getAllUsers() {
        return userServiceRepository.findAll();
    }


    @PostMapping
    public UserService createUser(@RequestBody UserService user) {
        return userServiceRepository.save(user);
    }

    // GET /api/users/{id}
    @GetMapping("/{id}")
    public UserService getUserById(@PathVariable Long id) {
        return userServiceRepository.findById(id).orElse(null);
    }

    // DELETE /api/users/{id}
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        userServiceRepository.deleteById(id);
    }
}
