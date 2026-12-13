package su.yuk1chan.userservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import su.yuk1chan.userservice.dto.RoleWithPrivilegesDTO;
import su.yuk1chan.userservice.dto.PagedResponse;
import su.yuk1chan.userservice.dto.RoleDTO;
import su.yuk1chan.userservice.mapper.RoleMapper;
import su.yuk1chan.userservice.service.RoleService;

@RestController
@RequestMapping("/api/roles")
@RequiredArgsConstructor
public class RoleController {
    private final RoleService roleService;
    private final RoleMapper roleMapper;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RoleDTO addRole(@RequestBody RoleWithPrivilegesDTO roleWithPrivilegesDTO) {
        return roleMapper.roleToRoleDTO(roleService.addRole(roleWithPrivilegesDTO));
    }

    @GetMapping
    public PagedResponse<RoleDTO> getRoles(
            @RequestParam Integer page,
            @RequestParam Integer size,
            @RequestParam String name) {
        return roleService.getRole(page, size, name);
    }

    @DeleteMapping("/{roleId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteRoleById(@PathVariable Long roleId) {
        roleService.deleteRoleById(roleId);
    }

    @PatchMapping("/{roleId}")
    public RoleDTO partUpdateRole(@PathVariable Long roleId, @RequestBody RoleWithPrivilegesDTO roleWithPrivilegesDTO) {
        return roleMapper.roleToRoleDTO(roleService.partUpdateRole(roleId, roleWithPrivilegesDTO));
    }

    @PutMapping("/{roleId}")
    public RoleDTO fullUpdateRole(@PathVariable Long roleId, @RequestBody RoleWithPrivilegesDTO roleWithPrivilegesDTO) {
        return roleMapper.roleToRoleDTO(roleService.fullUpdateRole(roleId, roleWithPrivilegesDTO));
    }
}
