package su.yuk1chan.userservice.dto;

import lombok.*;
import su.yuk1chan.userservice.enums.Status;

@Getter
@Setter
@EqualsAndHashCode
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class UserDTO {
    private String firstName;
    private String lastName;
    private String surname;
    private String company;
    private String phoneNumber;
    private String email;
    private Status status;
    private RoleDTO role;
}
