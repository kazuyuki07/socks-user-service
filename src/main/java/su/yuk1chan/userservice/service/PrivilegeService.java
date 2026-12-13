package su.yuk1chan.userservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import su.yuk1chan.userservice.dto.PrivilegeDTO;
import su.yuk1chan.userservice.entity.Privilege;
import su.yuk1chan.userservice.exceptions.NotFoundException;
import su.yuk1chan.userservice.mapper.PrivilegeMapper;
import su.yuk1chan.userservice.repository.PrivilegeRepository;

@Service
@RequiredArgsConstructor
public class PrivilegeService {
    private final PrivilegeRepository privilegeRepository;
    private final PrivilegeMapper privilegeMapper;

    @Transactional
    public Privilege addPrivilege(PrivilegeDTO privilegeDTO) {
        return privilegeRepository.save(privilegeMapper.privilegeDTOtoPrivilege(privilegeDTO));
    }

    @Transactional
    public void deletePrivilegeById(Long id) {
        Privilege foundPrivilege = privilegeRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Не найдена привилегия id: " + id)
        );
        privilegeRepository.delete(foundPrivilege);
    }

    @Transactional
    public Privilege fullUpdatePrivilege(Long id, PrivilegeDTO privilegeDTO) {
        Privilege foundPrivilege = privilegeRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Не найдена привилегия id: " + id)
        );

        privilegeMapper.fullUpdatePrivilege(privilegeDTO, foundPrivilege);

        return privilegeRepository.save(foundPrivilege);
    }

    @Transactional
    public Privilege partUpdatePrivilege(Long id, PrivilegeDTO privilegeDTO) {
        Privilege foundPrivilege = privilegeRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Не найдена привилегия id: " + id)
                );

        privilegeMapper.patchUpdatePrivilege(privilegeDTO, foundPrivilege);

        return privilegeRepository.save(foundPrivilege);
    }
}
