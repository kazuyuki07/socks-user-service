package su.yuk1chan.userservice.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class RoleWithPrivilegesDTO extends RoleDTO{
    private List<Long> privilegeIds;

    public RoleWithPrivilegesDTO(String name, String description, List<Long> privilegeIds) {
        super(name, description);
        this.privilegeIds = privilegeIds;
    }
}
