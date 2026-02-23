package com.yourorg.cse344_backend.controller;

import com.yourorg.cse344_backend.entity.*;
import com.yourorg.cse344_backend.repository.*;
import com.yourorg.cse344_backend.security.JwtService;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserRepository          users;
    private final RefreshTokenRepository  refreshRepo;
    private final PasswordEncoder         encoder;
    private final JwtService              jwt;

    /* ---------- REGISTER ---------- */
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/register")
    public void register(@RequestBody RegisterRequest r){
        if (users.existsByEmail(r.email()))
            throw new IllegalArgumentException("E-mail already used");

        User u = new User(null, r.name(), r.email(),
                encoder.encode(r.password()),
                "ROLE_USER");
        users.save(u);
    }

    /* ---------- LOGIN ---------- */
    @PostMapping("/login")
    public Map<String,String> login(@RequestBody LoginRequest req){

        User u = users.findByEmail(req.email())
                .orElseThrow(() -> new IllegalArgumentException("Wrong credentials"));

        if (!encoder.matches(req.password(), u.getPassword()))
            throw new IllegalArgumentException("Wrong credentials");

        UserDetails ud = toUserDetails(u);

        /* ► Access & Refresh */
        String access  = jwt.generateAccess(ud);
        String refresh = jwt.generateRefresh(ud);

        /* ► Refresh'i DB'ye kaydet (her girişte eskiyi sil) */
        refreshRepo.deleteByUserId(u.getId());
        refreshRepo.save(new RefreshToken(refresh,
                Instant.now().plusSeconds(7*24*3600), u));

        return Map.of("access_token", access,
                "refresh_token", refresh);
    }

    /* ---------- REFRESH ---------- */
    @PostMapping("/refresh")
    public Map<String,String> refresh(@RequestBody Map<String,String> body){

        String refreshToken = body.get("refresh_token");
        if (refreshToken == null)
            throw new IllegalArgumentException("refresh_token missing");

        RefreshToken rt = refreshRepo.findByToken(refreshToken)
                .orElseThrow(() -> new IllegalArgumentException("Invalid refresh"));

        if (rt.getExpiresAt().isBefore(Instant.now()))
            throw new IllegalArgumentException("Refresh expired");

        UserDetails ud = toUserDetails(rt.getUser());
        if (!jwt.isRefreshValid(refreshToken, ud))
            throw new IllegalArgumentException("Refresh invalid");

        String newAccess = jwt.generateAccess(ud);
        return Map.of("access_token", newAccess);
    }

    /* ---------- Yardım ---------- */
    private UserDetails toUserDetails(User u){
        var auth = Arrays.stream(u.getRoles().split(","))
                .map(SimpleGrantedAuthority::new).toList();
        return new org.springframework.security.core.userdetails.User(
                u.getEmail(), u.getPassword(), auth);
    }

    /* ---------- DTO ---------- */
    public record RegisterRequest(
            @NotBlank String name,
            @Email    String email,
            @NotBlank String password){}
    public record LoginRequest(
            @Email    String email,
            @NotBlank String password){}
}
