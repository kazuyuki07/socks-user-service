package su.yuk1chan.userservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import su.yuk1chan.userservice.dto.PrivilegeDTO;
import su.yuk1chan.userservice.mapper.PrivilegeMapper;
import su.yuk1chan.userservice.service.PrivilegeService;

@RestController
@RequestMapping("/api/privileges")
@RequiredArgsConstructor
public class PrivilegeController {
    private final PrivilegeService privilegeService;
    private final PrivilegeMapper privilegeMapper;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PrivilegeDTO addPrivilege(@RequestBody PrivilegeDTO privilegeDTO) {
        return privilegeMapper.privilegeToPrivilegeDTO(privilegeService.addPrivilege(privilegeDTO));
    }

    @DeleteMapping("/{privilegeId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletePrivilegeById(@PathVariable Long privilegeId) {
        privilegeService.deletePrivilegeById(privilegeId);
    }

    @PutMapping("/{privilegeId}")
    public PrivilegeDTO fullUpdatePrivilege(@PathVariable Long privilegeId, @RequestBody PrivilegeDTO privilegeDTO) {
        return privilegeMapper.privilegeToPrivilegeDTO(privilegeService.fullUpdatePrivilege(privilegeId, privilegeDTO));
    }

    @PatchMapping("/{privilegeId}")
    public PrivilegeDTO partUpdatePrivilege(@PathVariable Long privilegeId, @RequestBody PrivilegeDTO privilegeDTO) {
        return privilegeMapper.privilegeToPrivilegeDTO(privilegeService.partUpdatePrivilege(privilegeId, privilegeDTO));
    }
}
