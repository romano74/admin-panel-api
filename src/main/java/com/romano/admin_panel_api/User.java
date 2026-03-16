package com.romano.admin_panel_api;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Data
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String googleId;

    @Column(unique = true, nullable = false)
    private String email;

    private String name;
    private String avatarUrl;

    private LocalDateTime createdAt;
    private LocalDateTime lastLoginAt;

    @PrePersist
    public void onCreate() {
        createdAt = LocalDateTime.now();
        lastLoginAt = LocalDateTime.now();
    }

    @PreUpdate
    public void onUpdate() {
        lastLoginAt = LocalDateTime.now();
    }
}