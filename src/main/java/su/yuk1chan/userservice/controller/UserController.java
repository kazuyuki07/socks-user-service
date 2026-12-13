package su.yuk1chan.userservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import su.yuk1chan.userservice.dto.CreateUserDTO;
import su.yuk1chan.userservice.dto.PagedResponse;
import su.yuk1chan.userservice.dto.UserDTO;
import su.yuk1chan.userservice.dto.UserUpdateDTO;
import su.yuk1chan.userservice.enums.Status;
import su.yuk1chan.userservice.mapper.UserMapper;
import su.yuk1chan.userservice.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    private final UserMapper userMapper;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserDTO addUser(@RequestBody CreateUserDTO createUserDTO) {
        return userMapper.userToUserDTO(userService.addUser(createUserDTO));
    }

    @DeleteMapping("/{userId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteUserById(@PathVariable Long userId) {
        userService.deleteUserById(userId);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public PagedResponse<UserDTO> getUsers(
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(defaultValue = "company") String sort,
            @RequestParam(required = false, name = "first_name") String firstName,
            @RequestParam(required = false, name = "first_names") List<String> firstNames,
            @RequestParam(required = false, name = "last_name") String lastName,
            @RequestParam(required = false, name = "last_names") List<String> lastNames,
            @RequestParam(required = false) String company,
            @RequestParam(required = false, name = "companies") List<String> companies,
            @RequestParam(required = false, name = "phone_number") String phoneNumber,
            @RequestParam(required = false, name = "phone_numbers") List<String> phoneNumbers,
            @RequestParam(required = false) String email,
            @RequestParam(required = false) List<String> emails,
            @RequestParam(required = false) Long roleId,
            @RequestParam(required = false) Status status
    ) {
        return userService.getUsers(
                page,
                size,
                firstName,
                firstNames,
                lastName,
                lastNames,
                company,
                companies,
                phoneNumber,
                phoneNumbers,
                email,
                emails,
                status,
                roleId,
                sort
        );
    }

    @PutMapping("/{userId}")
    @ResponseStatus(HttpStatus.OK)
    public UserDTO fullUpdateUser(@PathVariable Long userId, @RequestBody UserUpdateDTO updatedUser) {
        return userMapper.userToUserDTO(userService.fullUpdateUser(userId, updatedUser));
    }

    @PatchMapping("/{userId}")
    @ResponseStatus(HttpStatus.OK)
    public UserDTO partUpdateUser(@PathVariable Long userId, @RequestBody UserUpdateDTO patchedUser) {
        return userMapper.userToUserDTO(userService.partUpdateUser(userId, patchedUser));
    }
}
