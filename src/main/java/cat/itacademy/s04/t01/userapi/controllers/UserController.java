package cat.itacademy.s04.t01.userapi.controllers;

import cat.itacademy.s04.t01.userapi.model.User;
import cat.itacademy.s04.t01.userapi.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserRepository userRepository;

    public UserController (UserRepository userRepository){
        this.userRepository = userRepository;
    }

    @GetMapping
    public List<User> getUsers(@RequestParam (required = false) String name,
                               @RequestParam (required = false) String email) {
        if (name != null && email != null) {
            return userRepository.searchByName(name)
                    .stream().filter(user -> user.email().equalsIgnoreCase(email))
                    .toList();
        }
        if (email != null) {
            return userRepository.findByEmail(email);
        }
        if (name != null) {
            return userRepository.searchByName(name);
        }
        return userRepository.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public User createUser(@Valid @RequestBody UserRequest request) {
        User user = new User(UUID.randomUUID(), request.name(), request.email());
        return userRepository.save(user);
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable UUID id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public void deleteAllUsers() {
        userRepository.deleteAll();
    }

}
