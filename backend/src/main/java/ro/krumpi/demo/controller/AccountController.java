package ro.krumpi.demo.controller;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ro.krumpi.common.model.Role;
import ro.krumpi.common.model.UserAccount;
import ro.krumpi.demo.repository.UserAccountRepository;

import java.util.List;

@RestController
@RequestMapping("/api/admin/accounts")
@RequiredArgsConstructor
public class AccountController {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(AccountController.class);
    private final UserAccountRepository userAccountRepository;
    public record AccountDTO(
            Long id, 
            String username, 
            String role, 
            String firstName, 
            String lastName, 
            String email, 
            String status, 
            String assignedRole
    ) {}

    @Operation(
            summary = "Get all accounts",
            description = "Returns a list of all actual registered accounts"
    )
    @GetMapping
    public List<AccountDTO> getAllRegisteredAccounts() {
        log.info("ACCOUNT_GET_ALL: Admin requesting all registered accounts");
        List<UserAccount> users = userAccountRepository.findAll();
        log.info("ACCOUNT_GET_ALL_RESULT: Found {} accounts in database", users.size());
        
        if (users.isEmpty()) {
            log.warn("ACCOUNT_GET_ALL_WARN: No accounts found in the 'users' table!");
        } else {
            users.forEach(u -> log.debug("ACCOUNT_FOUND: ID={}, Username={}, Role={}", u.getId(), u.getUsername(), u.getRole()));
        }

        return users.stream()
                .map(user -> {
                    // Try to extract names from username if it's an email, or leave as "-"
                    String firstName = "-";
                    String lastName = "-";
                    if (user.getUsername().contains("@")) {
                        firstName = user.getUsername().split("@")[0];
                    }
                    
                    return new AccountDTO(
                            user.getId(), 
                            user.getUsername(), 
                            user.getRole().name(),
                            firstName,
                            lastName,
                            user.getUsername(), // Use username as email
                            "ACTIVE",           // Default status
                            user.getRole().name()
                    );
                })
                .toList();
    }

    @Operation(summary = "Update assigned role for an account")
    @PutMapping("/{id}/role")
    public AccountDTO updateRole(
            @PathVariable Long id,
            @RequestBody String assignedRole
    ) {
        log.info("ACCOUNT_ROLE_UPDATE_ATTEMPT: Updating role for user ID: {} to {}", id, assignedRole);
        Role role;
        try {
            role = Role.valueOf(assignedRole.replace("\"", ""));
        } catch (Exception e) {
            log.error("ACCOUNT_ROLE_UPDATE_ERROR: Invalid role string: {}", assignedRole);
            throw new IllegalArgumentException("Invalid role: " + assignedRole);
        }

        UserAccount user = userAccountRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("ACCOUNT_ROLE_UPDATE_ERROR: User ID {} not found", id);
                    return new RuntimeException("User not found");
                });

        user.setRole(role);
        userAccountRepository.save(user);
        log.info("ACCOUNT_ROLE_UPDATE_SUCCESS: Role updated for user {}", user.getUsername());

        String firstName = "-";
        if (user.getUsername().contains("@")) {
            firstName = user.getUsername().split("@")[0];
        }

        return new AccountDTO(
                user.getId(), 
                user.getUsername(), 
                user.getRole().name(),
                firstName,
                "-",
                user.getUsername(),
                "ACTIVE",
                user.getRole().name()
        );
    }

    @Operation(summary = "Get account by ID")
    @GetMapping("/{id}")
    public AccountDTO getAccountById(@PathVariable Long id) {
        log.info("ACCOUNT_GET_BY_ID: Fetching account details for ID: {}", id);
        UserAccount user = userAccountRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("ACCOUNT_NOT_FOUND: User ID {} not found", id);
                    return new RuntimeException("User not found");
                });

        String firstName = "-";
        if (user.getUsername().contains("@")) {
            firstName = user.getUsername().split("@")[0];
        }

        return new AccountDTO(
                user.getId(), 
                user.getUsername(), 
                user.getRole().name(),
                firstName,
                "-",
                user.getUsername(),
                "ACTIVE",
                user.getRole().name()
        );
    }
}