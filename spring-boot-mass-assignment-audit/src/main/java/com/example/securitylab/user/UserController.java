package com.example.securitylab.user;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api")
public class UserController {
    private final UserService userService;
    public UserController(UserService userService) { this.userService = userService; }

    // INTENTIONALLY VULNERABLE LOCAL DEMO. Never deploy this endpoint.
    @PostMapping("/demo/vulnerable-register")
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse vulnerableRegister(@RequestBody AppUser user) {
        return userService.registerUnsafely(user);
    }

    // Secure pattern: allow-listed DTO; role is assigned by trusted server code.
    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse secureRegister(@Valid @RequestBody RegisterRequest request) {
        return userService.registerSecurely(request);
    }
}
