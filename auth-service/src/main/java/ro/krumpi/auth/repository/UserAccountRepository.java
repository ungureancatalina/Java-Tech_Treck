package ro.krumpi.auth.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.krumpi.common.model.UserAccount;
import java.util.Optional;

public interface UserAccountRepository extends JpaRepository<UserAccount, Long> {
    Optional<UserAccount> findByUsername(String username);
}
