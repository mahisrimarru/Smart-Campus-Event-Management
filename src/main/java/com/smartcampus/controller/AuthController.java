package com.smartcampus.controller;

import com.smartcampus.entity.User;
import com.smartcampus.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin
public class AuthController {
    private final UserRepository users;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public Map<String,Object> register(@RequestBody Map<String,Object> body) {
        String email = String.valueOf(body.get("email")).trim().toLowerCase();
        if (users.findByEmail(email).isPresent()) throw new ResponseStatusException(HttpStatus.CONFLICT, "Email is already registered");
        User user = User.builder()
            .fullName(String.valueOf(body.getOrDefault("fullName","")))
            .email(email)
            .studentId(String.valueOf(body.getOrDefault("studentId","")))
            .phone(String.valueOf(body.getOrDefault("phone","")))
            .department(String.valueOf(body.getOrDefault("department","")))
            .academicYear(String.valueOf(body.getOrDefault("academicYear","")))
            .passwordHash(passwordEncoder.encode(String.valueOf(body.get("password"))))
            .role(String.valueOf(body.getOrDefault("role","STUDENT")).toUpperCase())
            .active(true)
            .build();
        users.save(user);
        return Map.of("message","Registration successful","user",publicUser(user));
    }

    @PostMapping("/login")
    public Map<String,Object> login(@RequestBody Map<String,String> body) {
        User user = users.findByEmail(body.get("email").trim().toLowerCase())
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password"));
        if (!user.isActive() || !passwordEncoder.matches(body.get("password"), user.getPasswordHash()))
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password");
        return Map.of("token","demo-session-"+user.getId(),"user",publicUser(user));
    }

    private Map<String,Object> publicUser(User user) {
        return Map.of("id", user.getId(), "fullName", user.getFullName(), "email", user.getEmail(),
            "studentId", user.getStudentId()==null?"":user.getStudentId(),
            "phone", user.getPhone()==null?"":user.getPhone(),
            "department", user.getDepartment()==null?"":user.getDepartment(),
            "academicYear", user.getAcademicYear()==null?"":user.getAcademicYear(),
            "role", user.getRole(), "active", user.isActive());
    }
}
