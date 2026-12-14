package su.yuk1chan.userservice.mapper;

import org.mapstruct.*;
import su.yuk1chan.userservice.dto.PrivilegeDTO;
import su.yuk1chan.userservice.entity.Privilege;


@Mapper(
        componentModel = "spring",
        builder = @Builder(disableBuilder = true)
)
public interface PrivilegeMapper {

    @Mapping(target = "id", ignore = true)
    Privilege privilegeDTOtoPrivilege(PrivilegeDTO privilegeDTO);

    PrivilegeDTO privilegeToPrivilegeDTO(Privilege privilege);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    void patchUpdatePrivilege(PrivilegeDTO privilegeDTO, @MappingTarget Privilege privilege);

    @Mapping(target = "id", ignore = true)
    void fullUpdatePrivilege(PrivilegeDTO privilegeDTO, @MappingTarget Privilege privilege);
}
