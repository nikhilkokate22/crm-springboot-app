
package com.mini_crm.controller;

import com.mini_crm.dto.LoginRequest;
import com.mini_crm.entity.User;
import com.mini_crm.repository.UserRepo;
import com.mini_crm.security.JwtUtils;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;

    public AuthController(UserRepo userRepo, PasswordEncoder passwordEncoder, JwtUtils jwtUtils) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtils = jwtUtils;
    }	@PostMapping("/register")
	public ResponseEntity<?> register(@Valid @RequestBody LoginRequest req) {
		if (userRepo.findByUsername(req.getUsername()).isPresent()) {
			Map<String, String> body = new HashMap<>();
			body.put("message", "username already exists");
			return ResponseEntity.status(HttpStatus.CONFLICT).body(body);
		}

		User user = new User();
		user.setUsername(req.getUsername());
		user.setPassword(passwordEncoder.encode(req.getPassword()));
		user.setRole("ROLE_USER");
		user.setEnabled(true);

		User saved = userRepo.save(user);
		Map<String, Object> body = new HashMap<>();
		body.put("id", saved.getId());
		body.put("username", saved.getUsername());
		return ResponseEntity.status(HttpStatus.CREATED).body(body);
	}

	@PostMapping("/login")
	public ResponseEntity<?> login(@Valid @RequestBody LoginRequest req) {
		return userRepo.findByUsername(req.getUsername())
				.map(user -> {
					if (passwordEncoder.matches(req.getPassword(), user.getPassword())) {
						String token = jwtUtils.generateToken(user.getUsername());
						Map<String, Object> body = new HashMap<>();
						body.put("token", token);
						body.put("username", user.getUsername());
						body.put("userId", user.getId());
						return ResponseEntity.ok(body);
					} else {
						return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
					}
				})
				.orElseGet(() -> ResponseEntity.status(HttpStatus.UNAUTHORIZED).build());
	}
}
