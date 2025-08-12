package com.example.auth.web;

import com.example.auth.security.JwtService;
import com.example.auth.user.User;
import com.example.auth.user.UserRepo;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final UserRepo repo;
    private final JwtService jwt;
    public AuthController(UserRepo repo, JwtService jwt) {this.repo = repo; this.jwt = jwt;}

    @PostMapping("/register")
    public User register(@RequestBody User u) {
        return repo.save(u);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User u) {
        var user = repo.findByUsername(u.getUsername()).orElse(null);
        if (user == null || !user.getPassword().equals(u.getPassword())) {
            return ResponseEntity.status(401).body("Invalid credentials");
        }
        return ResponseEntity.ok(jwt.generate(user.getUsername()));
    }
}
