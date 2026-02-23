package com.yourorg.cse344_backend.dto;

public record RecipeCardDto(
        Long id,
        String title,
        int prepMinutes,
        int totalCalories,
        String dietType) {}
