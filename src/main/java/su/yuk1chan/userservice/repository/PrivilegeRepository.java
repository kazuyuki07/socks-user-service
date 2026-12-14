package su.yuk1chan.userservice.repository;

import org.mapstruct.Named;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import su.yuk1chan.userservice.entity.Privilege;

import java.util.Collection;
import java.util.List;

@Repository
public interface PrivilegeRepository extends JpaRepository<Privilege, Long> {
    // * This method uses for making List<Privilege> from privilegeIds as Collection<Long>
    @Named("privilegesFromIds")
    @Query("SELECT p FROM Privilege p WHERE p.id in :privilegeIds")
    List<Privilege> findAllByIds(@Param("privilegeIds") Collection<Long> privilegeIds);
}
