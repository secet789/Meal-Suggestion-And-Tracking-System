// src/main/java/com/yourorg/cse344_backend/controller/UserController.java
package com.yourorg.cse344_backend.controller;

import com.yourorg.cse344_backend.entity.User;
import com.yourorg.cse344_backend.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    /**
     * Yeni kullanıcı kaydı için örnek endpoint.
     * JSON gövdesi olarak name/email/password bekler.
     */
    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody User req) {
        userService.createUser(
                req.getName(),
                req.getEmail(),
                req.getPassword()   // burada doğru getter: getPassword()
        );
        return ResponseEntity.ok("Kullanıcı oluşturuldu: " + req.getEmail());
    }

    /**
     * Authenticated endpoint:
     * JWT doğrulandıktan sonra gelen principal üzerinden kullanıcı email'ini alır.
     */
    @GetMapping("/me")
    public ResponseEntity<String> me(Principal principal) {
        String email = principal.getName();
        return ResponseEntity.ok("Hoş geldiniz, " + email);
    }

    // İleride CRUD veya profil güncelleme gibi diğer user-işlemlerini de ekleyebilirsin.
}
