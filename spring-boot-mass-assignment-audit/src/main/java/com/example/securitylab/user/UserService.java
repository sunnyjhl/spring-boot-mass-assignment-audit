package com.example.securitylab.user;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
@Service
public class UserService {
    private final AppUserRepository repository;
    private final PasswordEncoder passwordEncoder;
    public UserService(AppUserRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }
    @Transactional
    public UserResponse registerSecurely(RegisterRequest request) {
        ensureEmailIsAvailable(request.getEmail());
        AppUser user = new AppUser();
        user.setEmail(request.getEmail());
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        user.setRole("USER"); // Trusted server-side assignment.
        return UserResponse.from(repository.save(user));
    }
    // Intentionally unsafe method used only by the local demonstration route.
    @Transactional
    public UserResponse registerUnsafely(AppUser user) {
        ensureEmailIsAvailable(user.getEmail());
        user.setPasswordHash(passwordEncoder.encode(user.getPasswordHash()));
        return UserResponse.from(repository.save(user));
    }
    private void ensureEmailIsAvailable(String email) {
        if (email == null || email.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email is required");
        }
        if (repository.existsByEmail(email)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email is already registered");
        }
    }
}
