package su.yuk1chan.userservice.service;

import org.hibernate.AssertionFailure;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import su.yuk1chan.userservice.dto.PrivilegeDTO;
import su.yuk1chan.userservice.entity.Privilege;
import su.yuk1chan.userservice.exceptions.NotFoundException;
import su.yuk1chan.userservice.mapper.PrivilegeMapper;
import su.yuk1chan.userservice.repository.PrivilegeRepository;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class PrivilegeServiceTest {
    @Autowired
    private PrivilegeService privilegeService;

    @Autowired
    private PrivilegeRepository privilegeRepository;

    @Autowired
    private PrivilegeMapper privilegeMapper;

    private Privilege buildTestPrivilegeForgetWarehouse() {
        return Privilege.builder()
                .systemName("FORGET_WAREHOUSE")
                .description("Забыть склад")
                .build();
    }

    @AfterEach
    void cleanData() {
        privilegeRepository.deleteAll();
    }

    @Test
    @Transactional
    void addPrivilegeSuccess() {
        PrivilegeDTO privilegeDTO = new PrivilegeDTO("FORGET_WAREHOUSE", "Забыть склад");

        Privilege result = privilegeService.addPrivilege(privilegeDTO);

        assertThat(result).isEqualTo(privilegeRepository.findById(
            result.getId()).orElseThrow(() -> new AssertionFailure("Не найдена привилегия id: " + result.getId()))
        );
    }

    @Test
    @Transactional
    void deletePrivilegeSuccess() {
        Privilege privilege = buildTestPrivilegeForgetWarehouse();
        privilegeRepository.save(privilege);

        assertTrue(privilegeRepository.existsById(privilege.getId()));

        privilegeService.deletePrivilegeById(privilege.getId());

        assertFalse(privilegeRepository.existsById(privilege.getId()));
    }

    @Test
    @Transactional
    void deletePrivilegeNotFoundFail() {
        Long privilegeId = 99L;
        NotFoundException exception = assertThrows(NotFoundException.class, () -> privilegeService.deletePrivilegeById(privilegeId));

        assertEquals("Не найдена привилегия id: " + privilegeId, exception.getMessage());
    }

    @Test
    @Transactional
    void fullUpdatePrivilegeSuccess() {
        Privilege privilege = buildTestPrivilegeForgetWarehouse();

        PrivilegeDTO privilegeDTO = new PrivilegeDTO(
                "REMEMBER_WAREHOUSE",
                "Вспомнить склад"
        );

        privilegeRepository.save(privilege);
        assertTrue(privilegeRepository.existsById(privilege.getId()));

        Privilege result = privilegeService.fullUpdatePrivilege(privilege.getId(), privilegeDTO);

        assertThat(result)
                .usingRecursiveComparison()
                .ignoringFields("id")
                .isEqualTo(privilegeMapper.privilegeDTOtoPrivilege(privilegeDTO));
    }

    @Test
    @Transactional
    void fullUpdatePrivilegeNotFoundFail() {
        Long privilegeId = 99L;
        PrivilegeDTO privilegeDTO = new PrivilegeDTO("REMEMBER_WAREHOUSE", "Вспомнить склад");

        NotFoundException exception = assertThrows(
                NotFoundException.class,
                () -> privilegeService.fullUpdatePrivilege(privilegeId, privilegeDTO)
        );

        assertEquals("Не найдена привилегия id: " + privilegeId, exception.getMessage());
    }

    @Test
    @Transactional
    void partUpdatePrivilegeSuccess() {
        Privilege privilege = buildTestPrivilegeForgetWarehouse();

        PrivilegeDTO privilegeDTO = new PrivilegeDTO();
        privilegeDTO.setDescription("Забыть все склады");

        privilegeRepository.save(privilege);
        assertTrue(privilegeRepository.existsById(privilege.getId()));

        Privilege result = privilegeService.partUpdatePrivilege(privilege.getId(), privilegeDTO);

        assertThat(result.getSystemName()).isEqualTo(privilege.getSystemName());
        assertThat(result.getDescription()).isEqualTo(privilegeDTO.getDescription());
    }

    @Test
    @Transactional
    void partUpdatePrivilegeNotFoundFail() {
        Long privilegeId = 99L;
        PrivilegeDTO privilegeDTO = new PrivilegeDTO();
        privilegeDTO.setSystemName("REMEMBER_WAREHOUSE");

        NotFoundException exception = assertThrows(
                NotFoundException.class,
                () -> privilegeService.partUpdatePrivilege(privilegeId, privilegeDTO)
        );

        assertEquals("Не найдена привилегия id: " + privilegeId, exception.getMessage());
    }
}
