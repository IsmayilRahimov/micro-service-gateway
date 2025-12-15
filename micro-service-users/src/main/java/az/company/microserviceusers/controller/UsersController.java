package az.company.microserviceusers.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Set;

@RestController
@RequestMapping("/api/users")

public class UsersController {
    @GetMapping("/show")
    public String showMessage() {
        return "This is Users Service";
    }

    @GetMapping
    public Set<String> showMessages() {
        return Set.of("This is Users Service");
    }


}
