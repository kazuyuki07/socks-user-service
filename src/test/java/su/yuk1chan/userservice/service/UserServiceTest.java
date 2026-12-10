package su.yuk1chan.userservice.service;

import org.hibernate.AssertionFailure;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import su.yuk1chan.userservice.dto.CreateUserDTO;
import su.yuk1chan.userservice.entity.User;
import su.yuk1chan.userservice.enums.Status;
import su.yuk1chan.userservice.exceptions.NotFoundException;
import su.yuk1chan.userservice.mapper.UserMapper;
import su.yuk1chan.userservice.repository.RoleRepository;
import su.yuk1chan.userservice.repository.UserRepository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
public class UserServiceTest {
    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private UserMapper userMapper;

    @Test
    void addUserSuccess() {
        CreateUserDTO dto = new CreateUserDTO(
                "Ivan", "Ivanov", "Ivanovich", "Pineapple Corp.",
                "+71234567890", "ivanov123@mail.ru", Status.ACTIVE, 2L
        );

        User user = userService.addUser(dto);

        assertThat(user).isEqualTo(userRepository.findById(user.getId())
                .orElseThrow(() -> new AssertionFailure("Не найден пользователь"))
        );
    }

    @Test
    void deleteUserSuccess() {
        User user = User.builder()
                .firstName("Ivan")
                .lastName("Ivanov")
                .surname("Ivanovich")
                .company("Pineapple Corp.")
                .phoneNumber("+71234567890")
                .email("ivanov123@mail.ru")
                .status(Status.ACTIVE)
                .role(roleRepository.getReferenceById(2L))
                .build();

        userRepository.save(user);

        userService.deleteUser(user.getId());

        assertFalse(userRepository.existsById(user.getId()));
    }

    @Test
    void deleteUserNotFoundUserFail() {
        Long id = 1L;
        NotFoundException exception = assertThrows(NotFoundException.class, () ->
                userService.deleteUser(id)
        );

        assertEquals("Не найден пользователь id: " + id, exception.getMessage());
    }

    // ...
}
