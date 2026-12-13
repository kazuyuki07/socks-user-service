package su.yuk1chan.userservice.mapper;

import org.mapstruct.*;
import su.yuk1chan.userservice.dto.CreateUserDTO;
import su.yuk1chan.userservice.dto.UserDTO;
import su.yuk1chan.userservice.dto.UserUpdateDTO;
import su.yuk1chan.userservice.entity.User;
import su.yuk1chan.userservice.repository.RoleRepository;

@Mapper(
        componentModel = "spring",
        builder = @Builder(disableBuilder = true),
        uses = RoleRepository.class
)
public interface UserMapper {
    UserDTO userToUserDTO(User user);

    @Mapping(target = "role", source = "roleId", qualifiedByName = "roleFromId")
    @Mapping(target = "id", ignore = true)
    User createUserDTOtoUser(CreateUserDTO createUserDTO);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "role.id", ignore = true)
    @Mapping(target = "role.privileges", ignore = true)
    User userDTOtoUser(UserDTO userDTO);

    @Mapping(target = "role", source = "roleId", qualifiedByName = "roleFromId")
    @Mapping(target = "id", ignore = true)
    User userUpdateDTOtoUser(UserUpdateDTO userUpdateDTO);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "role", source = "roleId", qualifiedByName = "roleFromId")
    void patchUpdateUser(UserUpdateDTO userUpdateDTO, @MappingTarget User user);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "role", source = "roleId", qualifiedByName = "roleFromId")
    void fullUpdateUser(UserUpdateDTO userDTO, @MappingTarget User user);
}
