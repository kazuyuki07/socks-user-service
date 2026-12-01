package su.yuk1chan.userservice.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
@ToString
public class PrivilegeDTO {
    private String systemName;
    private String description;
}
