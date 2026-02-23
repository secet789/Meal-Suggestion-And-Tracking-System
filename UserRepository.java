package com.yourorg.cse344_backend.dto;

import java.util.List;

public record RecipeDetailDto(
        Long id,
        String title,
        int prepMinutes,
        int totalCalories,
        String dietType,
        List<IngredientDto> ingredients) {}
