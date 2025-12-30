package com.example.VolunteerBackend.volunteerController;

import com.example.VolunteerBackend.volunteerService.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/volunteermatch")
@CrossOrigin(origins = "*")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> data) {

        System.out.println("Received login request: " + data);

        String username = data.get("username");
        String password = data.get("password");

        if (username == null || password == null) {
            return ResponseEntity.badRequest()
                    .body(Map.of("status", "fail", "message", "Missing username or password"));
        }

        boolean valid = service.authenticate(username, password);

        if (valid) {
            return ResponseEntity.ok(Map.of("status", "success", "message", "Login successful!"));
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("status", "fail", "message", "Invalid credentials"));
        }
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody com.example.VolunteerBackend.Model.User request) {
        com.example.VolunteerBackend.Model.User newUser = new com.example.VolunteerBackend.Model.User();
        newUser.setUsername(request.getUsername());
        newUser.setPassword(request.getPassword());

        com.example.VolunteerBackend.Model.User savedUser = service.registerUser(newUser);

        if (savedUser != null) {
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(Map.of("status", "success", "message", "User registered successfully."));
        } else {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("status", "error", "message", "Username is already taken."));
        }
    }


}
