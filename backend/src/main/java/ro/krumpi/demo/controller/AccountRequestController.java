package ro.krumpi.demo.controller;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ro.krumpi.demo.dto.account.AccountRequestStatusDTO;
import ro.krumpi.demo.dto.account.AskAccountRequestDTO;
import ro.krumpi.common.model.AccountRequest;
import ro.krumpi.demo.service.AccountRequestService;

import java.util.Map;

@RestController
@RequestMapping("/api/account-requests")
public class AccountRequestController {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(AccountRequestController.class);

    private final AccountRequestService service;

    public AccountRequestController(AccountRequestService service) {
        this.service = service;
    }

    @Operation(
            summary = "Create a request",
            description = "Create an account request"
    )
    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody AskAccountRequestDTO dto) {
        log.info("ACCOUNT_REQUEST_CREATE: Received request for email: {}", dto.email());
        AccountRequest saved = service.createRequest(dto);
        log.info("ACCOUNT_REQUEST_SUCCESS: Request created with ID: {} for email: {}", saved.getId(), dto.email());
        return ResponseEntity.ok(Map.of(
                "id", saved.getId(),
                "status", saved.getStatus().name()
        ));
    }

    @Operation(
            summary = "Check status",
            description = "Check status for an account request"
    )
    @GetMapping("/status")
    public ResponseEntity<AccountRequestStatusDTO> status(@RequestParam String email) {
        log.info("ACCOUNT_REQUEST_STATUS: Checking status for email: {}", email);
        AccountRequestStatusDTO status = service.getStatusByEmail(email);
        log.info("ACCOUNT_REQUEST_STATUS_RESULT: Status for {} is {}", email, status.status());
        return ResponseEntity.ok(status);
    }



}
