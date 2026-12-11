package com.smartcampus.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="user_id")
    private Long id;
    @Column(nullable = false)
    private String fullName;
    @Column(unique = true, nullable = false)
    private String email;
    private String studentId;
    private String phone;
    private String department;
    private String academicYear;
    @Column(nullable = false)
    private String passwordHash;
    @Column(nullable = false)
    private String role = "STUDENT";
    private boolean active = true;
}
