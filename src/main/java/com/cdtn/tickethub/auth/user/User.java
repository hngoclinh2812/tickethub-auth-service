package com.cdtn.tickethub.auth.user;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

/** Tài khoản người dùng, bảng auth.users. */
@Entity
@Table(name = "users")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(name = "password_hash", nullable = false)
    private String passwordHash;

    @Column(name = "full_name", nullable = false)
    private String fullName;

    @Column(nullable = false)
    private String phone;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    public static User create(String email, String passwordHash, String fullName, String phone) {
        User u = new User();
        u.email = email;
        u.passwordHash = passwordHash;
        u.fullName = fullName;
        u.phone = phone;
        u.createdAt = Instant.now();
        return u;
    }
}
