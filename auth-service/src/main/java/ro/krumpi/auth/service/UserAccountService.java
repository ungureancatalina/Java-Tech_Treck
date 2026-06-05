package ro.krumpi.auth.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import ro.krumpi.auth.repository.UserAccountRepository;
import ro.krumpi.common.dto.RegisterRequestDTO;
import ro.krumpi.common.model.Role;
import ro.krumpi.common.model.UserAccount;

@Service
public class UserAccountService {

    private final UserAccountRepository repository;
    private final PasswordEncoder passwordEncoder;

    public UserAccountService(UserAccountRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserAccount findByUsername(String username) {
        return repository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found: " + username));
    }

    public UserAccount register(RegisterRequestDTO request) {
        if (repository.findByUsername(request.username()).isPresent()) {
            throw new RuntimeException("Username already exists");
        }

        UserAccount user = UserAccount.builder()
                .username(request.username())
                .password(passwordEncoder.encode(request.password()))
                .role(Role.USER)
                .build();

        return repository.save(user);
    }
}
