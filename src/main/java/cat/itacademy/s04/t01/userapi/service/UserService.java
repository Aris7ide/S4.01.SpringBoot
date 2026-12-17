package cat.itacademy.s04.t01.userapi.service;

import cat.itacademy.s04.t01.userapi.model.User;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserService {
    List<User> getUsers(String name, String email);
    User createUser(String name, String email);
    Optional<User> getUserById(UUID id);
    void deleteAllUsers();
}
