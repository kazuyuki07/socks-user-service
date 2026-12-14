package su.yuk1chan.userservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import su.yuk1chan.userservice.dto.RoleWithPrivilegesDTO;
import su.yuk1chan.userservice.dto.PagedResponse;
import su.yuk1chan.userservice.dto.RoleDTO;
import su.yuk1chan.userservice.entity.Role;
import su.yuk1chan.userservice.exceptions.NotFoundException;
import su.yuk1chan.userservice.mapper.RoleMapper;
import su.yuk1chan.userservice.repository.RoleRepository;
import su.yuk1chan.userservice.repository.specification.RoleSpecification;

@Service
@RequiredArgsConstructor
public class RoleService {
    private final RoleRepository roleRepository;
    private final RoleMapper roleMapper;

    @Transactional
    public Role addRole(RoleWithPrivilegesDTO roleWithPrivilegesDTO) {
        return roleRepository.save(roleMapper.roleWithPrivilegesDTOtoRole(roleWithPrivilegesDTO));
    }

    public PagedResponse<RoleDTO> getRole(
            Integer page,
            Integer size,
            String name) {
        Specification<Role> roleSpecification = Specification.where(RoleSpecification.nameFilter(name));
        Page<Role> roles = roleRepository.findAll(
                roleSpecification,
                PageRequest.of(page, size)
        );

        return PagedResponse.from(roles.map(roleMapper::roleToRoleDTO));
    }

    @Transactional
    public void deleteRoleById(Long id) {
        Role foundRole = roleRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Не найдена роль id: " + id));
        roleRepository.delete(foundRole);
    }

    @Transactional
    public Role fullUpdateRole(Long id, RoleWithPrivilegesDTO roleWithPrivilegesDTO) {
        Role foundRole = roleRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Не найдена роль id: " + id));

        roleMapper.fullUpdateRole(roleWithPrivilegesDTO, foundRole);

        return roleRepository.save(foundRole);
    }

    @Transactional
    public Role partUpdateRole(Long id, RoleWithPrivilegesDTO roleWithPrivilegesDTO) {
        Role foundRole = roleRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Не найдена роль id: " + id));

        roleMapper.patchUpdateRole(roleWithPrivilegesDTO, foundRole);

        return roleRepository.save(foundRole);
    }
}
