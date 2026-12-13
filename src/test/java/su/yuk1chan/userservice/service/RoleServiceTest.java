package su.yuk1chan.userservice.service;

import org.hibernate.AssertionFailure;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import su.yuk1chan.userservice.dto.RoleWithPrivilegesDTO;
import su.yuk1chan.userservice.entity.Privilege;
import su.yuk1chan.userservice.entity.Role;
import su.yuk1chan.userservice.exceptions.NotFoundException;
import su.yuk1chan.userservice.mapper.RoleMapper;
import su.yuk1chan.userservice.repository.PrivilegeRepository;
import su.yuk1chan.userservice.repository.RoleRepository;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class RoleServiceTest {
    @Autowired
    private RoleService roleService;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PrivilegeRepository privilegeRepository;

    @Autowired
    private RoleMapper roleMapper;

    @AfterEach
    void cleanData() {
        roleRepository.deleteAll();
    }

    @Test
    @Transactional
    void addRoleSuccess() {
        RoleWithPrivilegesDTO roleWithPrivilegesDTO = new RoleWithPrivilegesDTO("deliver", "Доставщик", List.of(1L, 2L));
        Role result = roleService.addRole(roleWithPrivilegesDTO);

        assertThat(result)
                .isEqualTo(roleRepository.findById(
                        result.getId()).orElseThrow(() -> new AssertionFailure("Не найден роль id: " + result.getId())
                )
        );
    }

    @Test
    @Transactional
    void deleteRoleSuccess() {
        Role role = Role.builder()
                .name("deliver")
                .description("Доставщик")
                .privileges(List.of())
                .build();

        roleRepository.save(role);

        assertTrue(roleRepository.existsById(role.getId()));

        roleService.deleteRoleById(role.getId());

        assertFalse(roleRepository.existsById(role.getId()));
    }

    @Test
    @Transactional
    void deleteRoleNotFoundFail() {
        Long roleId = 1L;
        NotFoundException exception = assertThrows(NotFoundException.class, () -> roleService.deleteRoleById(roleId));

        assertEquals("Не найден роль id: " + roleId, exception.getMessage());
    }
    // ...
}
