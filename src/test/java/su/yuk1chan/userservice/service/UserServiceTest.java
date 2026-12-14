package su.yuk1chan.userservice.service;

import org.hibernate.AssertionFailure;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import su.yuk1chan.userservice.dto.CreateUserDTO;
import su.yuk1chan.userservice.dto.PagedResponse;
import su.yuk1chan.userservice.dto.UserDTO;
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

    private User buildTestUserIvan() {
        return User.builder()
                .firstName("Ivan")
                .lastName("Ivanov")
                .surname("Ivanovich")
                .company("Pineapple Corp.")
                .phoneNumber("+71234567890")
                .email("ivanov123@mail.ru")
                .status(Status.ACTIVE)
                .role(roleRepository.getReferenceById(2L))
                .build();
    }

    private User buildTestUserAlexey() {
        return User.builder()
                .firstName("Alexey")
                .lastName("Alexeyev")
                .surname("Alexeyevich")
                .company("Cinnamon Corp.")
                .phoneNumber("+79991234567")
                .email("alexeyev123@mail.ru")
                .status(Status.BLOCK)
                .role(roleRepository.getReferenceById(2L))
                .build();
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
        User user = buildTestUserIvan();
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
        User user = buildTestUserIvan();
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
        User user = buildTestUserIvan();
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

    @Test
    @Transactional
    void getUserSuccess() {
        User user = buildTestUserIvan();
        User user1 = buildTestUserAlexey();
        userRepository.save(user);
        userRepository.save(user1);

        PagedResponse<UserDTO> result = userService.getUsers(
                0, 10,
                null, null,
                null, null,
                null, null,
                null, null,
                null, null,
                null, null,
                "-first_name"
        );

        assertThat(result.getContent().get(0)).isEqualTo(userMapper.userToUserDTO(user));
        assertThat(result.getContent().get(1)).isEqualTo(userMapper.userToUserDTO(user1));
    }

    @Test
    @Transactional
    void getUserEmptySuccess() {
        PagedResponse<UserDTO> result = userService.getUsers(
                0, 10,
                null, null,
                null, null,
                null, null,
                null, null,
                null, null,
                null, 1L,
                "-first_name"
        );

        assertThat(result.getTotalElements()).isEqualTo(0L);
    }
}
