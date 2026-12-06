package su.yuk1chan.userservice.dto;

import lombok.*;
import su.yuk1chan.userservice.enums.Status;

@Getter
@Setter
@EqualsAndHashCode
@AllArgsConstructor
@NoArgsConstructor
public class UserUpdateDTO {
    private String firstName;
    private String lastName;
    private String surname;
    private String company;
    private String phoneNumber;
    private String email;
    private Status status;
    private Long roleId;
}
