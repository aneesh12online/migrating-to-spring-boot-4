package com.example.features;

import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/** API versioning: the version is read from the X-API-Version header (see application.yml). */
@RestController
public class GreetingController {

    @GetMapping(path = "/greeting", version = "1")
    public Map<String, String> v1() {
        return Map.of("message", "Hello");
    }

    @GetMapping(path = "/greeting", version = "2")
    public Map<String, String> v2() {
        return Map.of("message", "Hello", "language", "en");
    }

    @GetMapping("/thread")
    public String thread() {
        return Thread.currentThread().isVirtual() ? "virtual" : "platform";
    }
}
