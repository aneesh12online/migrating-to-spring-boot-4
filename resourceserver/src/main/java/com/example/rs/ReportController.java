package com.example.rs;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
class ReportController {
    @GetMapping("/reports/summary")
    String summary(@AuthenticationPrincipal Jwt jwt) {
        return "report for " + jwt.getSubject();
    }
}
