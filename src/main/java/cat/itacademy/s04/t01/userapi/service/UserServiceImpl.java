package cat.itacademy.s04.t01.userapi.service;

import cat.itacademy.s04.t01.userapi.model.User;
import cat.itacademy.s04.t01.userapi.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class UserServiceImpl implements  UserService{
    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public List<User> getUsers (String name, String email) {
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

    @Override
    public User createUser(String name, String email) {
        if (userRepository.existsByEmail(email)) {
            throw new EmailAlreadyExists(email);
        }
        User user = new User(UUID.randomUUID(), name, email);
        return userRepository.save(user);
    }

    @Override
    public Optional<User> getUserById(UUID id){
        return userRepository.findById(id);
    }

    @Override
    public void deleteAllUsers() {
        userRepository.deleteAll();
    }
}
