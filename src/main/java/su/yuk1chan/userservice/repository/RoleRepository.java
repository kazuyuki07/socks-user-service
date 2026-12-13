package su.yuk1chan.userservice.repository;

import org.jspecify.annotations.NullMarked;
import org.mapstruct.Named;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import su.yuk1chan.userservice.entity.Role;


@Repository
public interface RoleRepository extends JpaRepository<Role, Long>, JpaSpecificationExecutor<Role> {
    // For UserMapper, that set role using role id reference
    @Override
    @Named("roleFromId")
    @NullMarked
    Role getReferenceById(Long id);
}
