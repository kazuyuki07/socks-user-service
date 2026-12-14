package su.yuk1chan.userservice.dto;

import lombok.*;

@Getter
@Setter
@EqualsAndHashCode
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class RoleDTO {
    private String name;
    private String description;
}
