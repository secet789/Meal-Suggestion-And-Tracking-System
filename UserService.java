package com.yourorg.cse344_backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String name;

    @Column(unique = true, nullable = false, length = 150)
    private String email;

    @Column(nullable = false)
    private String password;

    /** Roller CSV – örn. ROLE_USER,ROLE_ADMIN */
    @Column(nullable = false, length = 120)
    private String roles;

    /* ---------- ctors ---------- */
    public User() {}
    public User(Long id, String name, String email, String password, String roles) {
        this.id       = id;
        this.name     = name;
        this.email    = email;
        this.password = password;
        this.roles    = roles;
    }

    /* ---------- getters ---------- */
    public Long   getId()       { return id; }
    public String getName()     { return name; }
    public String getEmail()    { return email; }
    public String getPassword() { return password; }
    public String getRoles()    { return roles; }

    /* ---------- setters ---------- */
    public void setId(Long id)            { this.id = id; }
    public void setName(String name)      { this.name = name; }
    public void setEmail(String email)    { this.email = email; }
    public void setPassword(String pass)  { this.password = pass; }
    public void setRoles(String roles)    { this.roles = roles; }
}
