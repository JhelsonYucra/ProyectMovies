package com.jhelson.movies.api;

import com.jhelson.movies.api.dto.*;
import com.jhelson.movies.model.*;
import com.jhelson.movies.repo.UserRepository;
import com.jhelson.movies.security.JwtService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository users;
    private final BCryptPasswordEncoder encoder;
    private final JwtService jwt;

    public AuthController(UserRepository users, BCryptPasswordEncoder encoder, JwtService jwt) {
        this.users = users; this.encoder = encoder; this.jwt = jwt;
    }

    @PostMapping("/login")
    public ResponseBase<AuthResponse> login(@Valid @RequestBody LoginRequest req) {
        String email = req.getEmail().toLowerCase();
        var user = users.findByEmail(email).orElse(null);
        if (user == null || !encoder.matches(req.getPassword(), user.getPasswordHash())) {
            return new ResponseBase<>("Invalid credentials", 1001, null);
        }
        String token = jwt.generate(email, user.getRole());
        return new ResponseBase<>("OK", 0, new AuthResponse(token, user.getEmail(), user.getRole().name()));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/register")
    public ResponseBase<Long> register(@Valid @RequestBody RegisterRequest req) {
        String email = req.getEmail().toLowerCase();
        if (users.existsByEmail(email)) {
            return new ResponseBase<>("Email already exists", 1002, null);
        }
        User u = new User();
        u.setEmail(email);
        u.setPasswordHash(encoder.encode(req.getPassword()));
        u.setRole(req.getRole() == null ? Role.USER : req.getRole());
        users.save(u);
        return new ResponseBase<>("Created", 0, u.getId());
    }
}
