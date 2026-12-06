package su.yuk1chan.userservice.mapper;

import org.mapstruct.Mapper;
import su.yuk1chan.userservice.dto.PrivilegeDTO;
import su.yuk1chan.userservice.entity.Privilege;

@Mapper(componentModel = "spring")
public interface PrivilegeMapper {
    Privilege privilegeDTOtoPrivilege(PrivilegeDTO privilegeDTO);
    PrivilegeDTO privilegeToPrivilegeDTO(Privilege privilege);
}
