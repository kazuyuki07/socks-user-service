package su.yuk1chan.userservice.repository.specification;


import org.springframework.data.jpa.domain.Specification;
import su.yuk1chan.userservice.entity.Role;


public class RoleSpecification {
    public static Specification<Role> nameFilter(String name) {
        return (root, _, builder) ->
                (name == null || name.isEmpty()) ? null : builder.like(builder.lower(
                        root.get("name")),
                        "%" + name.trim().toLowerCase() + "%");
    }
}
