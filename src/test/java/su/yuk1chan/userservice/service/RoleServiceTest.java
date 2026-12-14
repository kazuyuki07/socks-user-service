package su.yuk1chan.userservice.service;

import org.hibernate.AssertionFailure;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import su.yuk1chan.userservice.dto.RoleWithPrivilegesDTO;
import su.yuk1chan.userservice.entity.Role;
import su.yuk1chan.userservice.exceptions.NotFoundException;
import su.yuk1chan.userservice.mapper.RoleMapper;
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
    private RoleMapper roleMapper;

    private Role buildTestRoleDeliver() {
        return Role.builder()
                .name("deliver")
                .description("Доставщик")
                .privileges(new ArrayList<>())
                .build();
    }

    @AfterEach
    void cleanData() {
        roleRepository.deleteAll();
    }

    @Test
    @Transactional
    void addRoleSuccess() {
        RoleWithPrivilegesDTO roleWithPrivilegesDTO = new RoleWithPrivilegesDTO(
                "deliver",
                "Доставщик",
                List.of(1L, 2L)
        );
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
        Role role = buildTestRoleDeliver();
        roleRepository.save(role);

        assertTrue(roleRepository.existsById(role.getId()));

        roleService.deleteRoleById(role.getId());

        assertFalse(roleRepository.existsById(role.getId()));
    }

    @Test
    @Transactional
    void deleteRoleNotFoundFail() {
        Long roleId = 99L;
        NotFoundException exception = assertThrows(NotFoundException.class, () -> roleService.deleteRoleById(roleId));

        assertEquals("Не найдена роль id: " + roleId, exception.getMessage());
    }

    @Test
    @Transactional
    void fullUpdateRoleSuccess() {
        Role role = buildTestRoleDeliver();

        RoleWithPrivilegesDTO roleWithPrivilegesDTO = new RoleWithPrivilegesDTO(
                "loader",
                "Грузчик",
                List.of(17L)
        );

        roleRepository.save(role);
        assertTrue(roleRepository.existsById(role.getId()));

        Role result = roleService.fullUpdateRole(role.getId(), roleWithPrivilegesDTO);

        assertThat(result)
                .usingRecursiveComparison()
                .ignoringFields("id")
                .isEqualTo(roleMapper.roleWithPrivilegesDTOtoRole(roleWithPrivilegesDTO));
    }

    @Test
    @Transactional
    void fullUpdateRoleNotFoundRoleFail() {
        Long roleId = 99L;
        RoleWithPrivilegesDTO roleWithPrivilegesDTO = new RoleWithPrivilegesDTO(
                "loader",
                "Грузчик",
                List.of(17L)
        );

        NotFoundException exception = assertThrows(
                NotFoundException.class,
                () -> roleService.fullUpdateRole(roleId, roleWithPrivilegesDTO)
        );

        assertEquals("Не найдена роль id: " + roleId, exception.getMessage());
    }

    @Test
    @Transactional
    void partUpdateRoleSuccess() {
        Role role = buildTestRoleDeliver();

        RoleWithPrivilegesDTO roleWithPrivilegesDTO = new RoleWithPrivilegesDTO();
        roleWithPrivilegesDTO.setDescription("Курьер");

        roleRepository.save(role);
        assertTrue(roleRepository.existsById(role.getId()));

        Role result = roleService.partUpdateRole(role.getId(), roleWithPrivilegesDTO);

        assertThat(result.getDescription()).isEqualTo(roleWithPrivilegesDTO.getDescription());
    }

    @Test
    @Transactional
    void partUpdateRoleNotFoundRoleFail() {
        Long roleId = 99L;
        RoleWithPrivilegesDTO roleWithPrivilegesDTO = new RoleWithPrivilegesDTO();
        roleWithPrivilegesDTO.setName("loader");

        NotFoundException exception = assertThrows(
                NotFoundException.class,
                () -> roleService.partUpdateRole(roleId, roleWithPrivilegesDTO)
        );

        assertEquals("Не найдена роль id: " + roleId, exception.getMessage());
    }

    // ...
}
