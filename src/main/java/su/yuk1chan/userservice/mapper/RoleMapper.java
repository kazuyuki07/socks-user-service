package su.yuk1chan.userservice.mapper;

import org.mapstruct.*;
import su.yuk1chan.userservice.dto.RoleWithPrivilegesDTO;
import su.yuk1chan.userservice.dto.RoleDTO;
import su.yuk1chan.userservice.entity.Role;
import su.yuk1chan.userservice.repository.PrivilegeRepository;

@Mapper(
        componentModel = "spring",
        builder = @Builder(disableBuilder = true),
        uses = PrivilegeRepository.class
)
public interface RoleMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "privileges", ignore = true)
    Role roleDTOtoRole(RoleDTO roleDTO);

    RoleDTO roleToRoleDTO(Role role);

    RoleWithPrivilegesDTO roleToCreateRoleDTO(Role role);

    // * By qualifiedByName privilege ids sets privileges as List<Privilege>
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "privileges", source = "privilegeIds", qualifiedByName = "privilegesFromIds")
    Role roleWithPrivilegesDTOtoRole(RoleWithPrivilegesDTO roleWithPrivilegesDTO);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "privileges", source = "privilegeIds", qualifiedByName = "privilegesFromIds")
    void patchUpdateRole(RoleWithPrivilegesDTO roleWithPrivilegesDTO, @MappingTarget Role role);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "privileges", source = "privilegeIds", qualifiedByName = "privilegesFromIds")
    void fullUpdateRole(RoleWithPrivilegesDTO roleWithPrivilegesDTO, @MappingTarget Role role);
}
