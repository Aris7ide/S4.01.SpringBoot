package cat.itacademy.s04.t01.userapi.service;

import cat.itacademy.s04.t01.userapi.model.User;
import cat.itacademy.s04.t01.userapi.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    UserRepository userRepository;

    @InjectMocks
    UserServiceImpl userServiceImpl;

    @Test
    void shouldCreateExceptionWhenEmailAlreadyExists() {
        when(userRepository.existsByEmail("aris@gmail.com")).thenReturn(true);

        assertThrows(EmailAlreadyExists.class, () -> userServiceImpl.createUser(null, "aris@gmail.com"));

        verify(userRepository, never()).save(any(User.class));

    }
}