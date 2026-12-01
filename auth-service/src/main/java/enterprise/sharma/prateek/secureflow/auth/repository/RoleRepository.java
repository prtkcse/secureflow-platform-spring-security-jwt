package enterprise.sharma.prateek.secureflow.auth.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import enterprise.sharma.prateek.secureflow.auth.entity.Role;
import enterprise.sharma.prateek.secureflow.auth.enums.RoleName;

public interface RoleRepository extends JpaRepository<Role, Long> {

	Optional<Role> findByName(RoleName name);

}
