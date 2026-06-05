package ro.krumpi.demo.repository;

import ro.krumpi.common.model.Role;
import ro.krumpi.common.model.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserAccountRepository extends JpaRepository<UserAccount, Long> {
    Optional<UserAccount> findByUsername(String username);
    boolean existsByUsername(String username);
    List<UserAccount> findByRoleAndManagedByIsNull(Role role);
    List<UserAccount> findByManagedBy(UserAccount managedBy);
}
