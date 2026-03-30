package ma.ens.springdocker.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/status")
public class StatusController {

    @GetMapping
    public Map<String, String> getStatus() {
        Map<String, String> response = new HashMap<>();
        response.put("service", "Spring Boot Docker App");
        response.put("status", "Running");
        return response;
    }
}
