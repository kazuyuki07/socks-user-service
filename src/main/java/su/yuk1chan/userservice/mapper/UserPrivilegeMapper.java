package su.yuk1chan.userservice.mapper;

import org.mapstruct.Mapper;
import su.yuk1chan.userservice.dto.UserPrivilegeDTO;
import su.yuk1chan.userservice.entity.UserPrivilege;

@Mapper(componentModel = "spring")
public interface UserPrivilegeMapper {
    UserPrivilege userPrivilegeDTOtoUserPrivilege(UserPrivilegeDTO userPrivilegeDTO);
    UserPrivilegeDTO userPrivilegeToUserPrivilegeDTO(UserPrivilege userPrivilege);
}
