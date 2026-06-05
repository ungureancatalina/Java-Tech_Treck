package ro.krumpi.demo.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/client-logs")
public class FrontendLogController {
    
    // Using a specific logger name to easily identify frontend logs
    private static final Logger log = LoggerFactory.getLogger("ro.krumpi.FRONTEND");

    @PostMapping
    public ResponseEntity<Void> receiveLog(@RequestBody Map<String, Object> logData) {
        String level = (String) logData.getOrDefault("level", "INFO");
        String message = (String) logData.getOrDefault("message", "No message");
        String user = (String) logData.getOrDefault("user", "Anonymous");

        String formattedMessage = String.format("[FRONTEND - %s] %s", user, message);

        if ("ERROR".equalsIgnoreCase(level)) {
            log.error(formattedMessage);
        } else if ("WARN".equalsIgnoreCase(level)) {
            log.warn(formattedMessage);
        } else if ("DEBUG".equalsIgnoreCase(level)) {
            log.debug(formattedMessage);
        } else {
            log.info(formattedMessage);
        }

        return ResponseEntity.ok().build();
    }
}
