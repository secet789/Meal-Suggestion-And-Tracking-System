package com.yourorg.cse344_backend.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "refresh_tokens")
public class RefreshToken {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 512)
    private String token;

    @Column(nullable = false)
    private Instant expiresAt;

    /* ----- kullanıcı ilişkisi ----- */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    public RefreshToken() {}
    public RefreshToken(String token, Instant exp, User user){
        this.token = token;
        this.expiresAt = exp;
        this.user = user;
    }

    /* getters */
    public String getToken()      { return token; }
    public Instant getExpiresAt() { return expiresAt; }
    public User getUser()         { return user; }
}
