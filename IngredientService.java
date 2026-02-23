package com.yourorg.cse344_backend.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.*;

@Entity
@Table(name = "recipes")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Recipe {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String title;

    @Column(nullable = false)
    private int prepMinutes;

    @Column(nullable = false)
    private int totalCalories;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private DietType dietType;

    @ManyToMany
    @JoinTable(
            name = "recipe_ingredients",
            joinColumns        = @JoinColumn(name = "recipe_id"),
            inverseJoinColumns = @JoinColumn(name = "ingredient_id")
    )
    @Builder.Default                       // <-- EKLENDİ
    private List<Ingredient> ingredients = new ArrayList<>();
}
