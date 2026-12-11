package com.colegio.gestionescolar.shared.email;

import com.colegio.gestionescolar.shared.email.port.EmailPort;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/emails")
@RequiredArgsConstructor
public class EmailController {

    private final EmailPort emailPort;

    @PostMapping("/welcome")
    public ResponseEntity<Void> sendWelcomeEmail(
            @RequestParam String to,
            @RequestParam String name,
            @RequestParam String lastName
    ) {
        emailPort.sendWelcomeEmail(to, name, lastName);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PostMapping("/verification-code")
    public ResponseEntity<Void> sendVerificationCode(
            @RequestParam String to,
            @RequestParam String username,
            @RequestParam String code
    ) {
        emailPort.sendVerificationCode(to, username, code);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}