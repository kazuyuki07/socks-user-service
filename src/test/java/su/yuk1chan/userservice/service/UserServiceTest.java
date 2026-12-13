package su.yuk1chan.userservice.service;

import org.hibernate.AssertionFailure;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import su.yuk1chan.userservice.dto.CreateUserDTO;
import su.yuk1chan.userservice.dto.UserUpdateDTO;
import su.yuk1chan.userservice.entity.User;
import su.yuk1chan.userservice.enums.Status;
import su.yuk1chan.userservice.exceptions.NotFoundException;
import su.yuk1chan.userservice.mapper.UserMapper;
import su.yuk1chan.userservice.repository.RoleRepository;
import su.yuk1chan.userservice.repository.UserRepository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class UserServiceTest {
    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private UserMapper userMapper;

    @AfterEach
    void cleanData() {
        userRepository.deleteAll();
    }

    @Test
    @Transactional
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
    @Transactional
    void deleteUserByIdSuccess() {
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

        assertTrue(userRepository.existsById(user.getId()));

        userService.deleteUserById(user.getId());

        assertFalse(userRepository.existsById(user.getId()));
    }

    @Test
    @Transactional
    void deleteUserNotFoundUserByIdFail() {
        Long id = 1L;
        NotFoundException exception = assertThrows(NotFoundException.class, () ->
                userService.deleteUserById(id)
        );

        assertEquals("Не найден пользователь id: " + id, exception.getMessage());
    }

    @Test
    @Transactional
    void fullUpdateUserSuccess() {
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

        UserUpdateDTO userUpdateDTO = new UserUpdateDTO(
                "Alexey",
                "Alexeyev",
                "Alexeyevich",
                "Cinnamon Corp.",
                "+79991234567",
                "alexeyev123@mail.ru",
                Status.BLOCK,
                2L
        );

        User result = userService.fullUpdateUser(user.getId(), userUpdateDTO);

        assertThat(result)
                .usingRecursiveComparison()
                .ignoringFields("id")
                .isEqualTo(userMapper.userUpdateDTOtoUser(userUpdateDTO)
        );
    }

    @Test
    @Transactional
    void fullUpdateUserNotFoundUserFail() {
        Long id = 1L;
        UserUpdateDTO userUpdateDTO = new UserUpdateDTO(
                "Alexey",
                "Alexeyev",
                "Alexeyevich",
                "Cinnamon Corp.",
                "+79991234567",
                "alexeyev123@mail.ru",
                Status.BLOCK,
                2L
        );
        NotFoundException exception = assertThrows(NotFoundException.class, () ->
            userService.fullUpdateUser(id, userUpdateDTO)
        );

        assertEquals("Не найден пользователь " + id, exception.getMessage());
    }

    @Test
    @Transactional
    void partUpdateUserSuccess() {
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

        UserUpdateDTO userUpdateDTO = new UserUpdateDTO();
        userUpdateDTO.setCompany("Orange Corp.");

        User result = userService.partUpdateUser(user.getId(), userUpdateDTO);

        assertThat(result.getCompany()).isEqualTo("Orange Corp.");
    }

    @Test
    @Transactional
    void partUpdateUserNotFoundUserFail() {
        Long id = 1L;
        UserUpdateDTO userUpdateDTO = new UserUpdateDTO();
        userUpdateDTO.setEmail("ivanov523@mail.ru");

        NotFoundException exception = assertThrows(NotFoundException.class, () ->
                userService.partUpdateUser(id, userUpdateDTO)
        );

        assertEquals("Не найден пользователь " + id, exception.getMessage());
    }

    // ...
}
