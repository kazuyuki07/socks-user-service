package su.yuk1chan.userservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import su.yuk1chan.userservice.dto.UserPrivilegeDTO;
import su.yuk1chan.userservice.mapper.UserPrivilegeMapper;
import su.yuk1chan.userservice.service.UserPrivilegeService;

@RestController
@RequestMapping("/api/user_privilege")
@RequiredArgsConstructor
public class UserPrivilegeController {
    private final UserPrivilegeService userPrivilegeService;
    private final UserPrivilegeMapper userPrivilegeMapper;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserPrivilegeDTO createUserPrivilege(@RequestBody UserPrivilegeDTO userPrivilegeDTO) {
        return userPrivilegeMapper.userPrivilegeToUserPrivilegeDTO(userPrivilegeService.createUserPrivilege(userPrivilegeDTO));
    }

    @PatchMapping("/{id}")
    public UserPrivilegeDTO partUpdateUserPrivilege(@PathVariable Long id, @RequestBody UserPrivilegeDTO userPrivilegeDTO) {
        return userPrivilegeMapper.userPrivilegeToUserPrivilegeDTO(userPrivilegeService.partUpdateUserPrivilege(id, userPrivilegeDTO));
    }

    @PutMapping("/{id}")
    public UserPrivilegeDTO fullUpdateUserPrivilege(@PathVariable Long id, @RequestBody UserPrivilegeDTO userPrivilegeDTO) {
        return userPrivilegeMapper.userPrivilegeToUserPrivilegeDTO(userPrivilegeService.fullUpdateUserPrivilege(id, userPrivilegeDTO));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteUserPrivilege(@PathVariable Long id) {
        userPrivilegeService.deleteUserPrivilege(id);
    }
}
