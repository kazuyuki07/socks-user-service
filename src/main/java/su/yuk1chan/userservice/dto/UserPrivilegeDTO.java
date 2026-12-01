package su.yuk1chan.userservice.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
@ToString
public class UserPrivilegeDTO {
    private UserDTO user;
    private List<PrivilegeDTO> privileges;
    private Boolean granted;
}
