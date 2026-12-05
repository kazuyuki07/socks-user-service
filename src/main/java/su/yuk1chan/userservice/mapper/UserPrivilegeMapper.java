package su.yuk1chan.userservice.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import su.yuk1chan.userservice.dto.UserPrivilegeDTO;
import su.yuk1chan.userservice.entity.UserPrivilege;

@Mapper(componentModel = "spring")
public interface UserPrivilegeMapper {
    UserPrivilege userPrivilegeDTOtoUserPrivilege(UserPrivilegeDTO userPrivilegeDTO);
    UserPrivilegeDTO userPrivilegeToUserPrivilegeDTO(UserPrivilege userPrivilege);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void patchUpdateUserPrivilege(UserPrivilegeDTO userPrivilegeDTO, @MappingTarget UserPrivilege userPrivilege);
    void fullUpdateUserPrivilege(UserPrivilegeDTO userPrivilegeDTO, @MappingTarget UserPrivilege userPrivilege);
}
