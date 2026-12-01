package su.yuk1chan.userservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import su.yuk1chan.userservice.entity.UserPrivilege;

@Repository
public interface UserPrivilegeRepository extends JpaRepository<UserPrivilege, Long> {
}
