package ro.krumpi.auth.controller;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import ro.krumpi.auth.service.UserAccountService;
import ro.krumpi.common.dto.LoginRequestDTO;
import ro.krumpi.common.dto.RegisterRequestDTO;
import ro.krumpi.common.dto.UserAccountDTO;
import ro.krumpi.common.mapper.UserAccountMapper;
import ro.krumpi.common.model.UserAccount;
import ro.krumpi.common.security.JwtUtil;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private static final Logger log = LoggerFactory.getLogger(AuthController.class);

    private final AuthenticationManager authenticationManager;
    private final UserAccountService userService;
    private final JwtUtil jwtUtil;

    public AuthController(AuthenticationManager authenticationManager,
                          UserAccountService userService,
                          JwtUtil jwtUtil) {
        this.authenticationManager = authenticationManager;
        this.userService = userService;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequestDTO dto) {
        try {
            Authentication auth = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(dto.username(), dto.password())
            );

            String token = jwtUtil.generateToken((UserDetails) auth.getPrincipal());
            UserAccount user = userService.findByUsername(dto.username());

            log.info("AUTH_SUCCESS: User {} logged in successfully", dto.username());

            Map<String, Object> response = new HashMap<>();
            response.put("token", token);
            response.put("type", "Bearer");
            response.put("id", user.getId());
            response.put("role", user.getRole().name());

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.warn("AUTH_FAILURE: Login attempt failed for user {}: {}", dto.username(), e.getMessage());
            return ResponseEntity.status(401).body(Map.of("message", "Invalid credentials"));
        }
    }

    @PostMapping("/register")
    public ResponseEntity<UserAccountDTO> register(@Valid @RequestBody RegisterRequestDTO request) {
        log.info("AUTH_REGISTER: Registering user: {}", request.username());
        UserAccount saved = userService.register(request);
        return ResponseEntity.ok(UserAccountMapper.toDTO(saved));
    }
}
