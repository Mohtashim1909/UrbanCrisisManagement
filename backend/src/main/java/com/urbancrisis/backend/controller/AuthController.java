package com.urbancrisis.backend.controller;

import com.urbancrisis.backend.dto.AuthRequest;
import com.urbancrisis.backend.dto.AuthResponse;
import com.urbancrisis.backend.model.User;
import com.urbancrisis.backend.repo.UserRepo;
import com.urbancrisis.backend.security.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepo userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthController(UserRepo userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody AuthRequest req){
        if (userRepository.findByUsername(req.username).isPresent()) return ResponseEntity.badRequest().body("username_taken");
        User u = new User();
        u.setUsername(req.username);
        u.setPassword(passwordEncoder.encode(req.password));
        userRepository.save(u);
        return ResponseEntity.ok("created");
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest req){
        var opt = userRepository.findByUsername(req.username);
        if (opt.isPresent()) {
            var u = opt.get();
            if (passwordEncoder.matches(req.password, u.getPassword())) {
                String token = jwtUtil.generateToken(u.getUsername());
                return ResponseEntity.ok(new AuthResponse(token));
            }
        }
        return ResponseEntity.status(401).build();
    }
}
