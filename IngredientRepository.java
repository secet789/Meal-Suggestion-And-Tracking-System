package com.yourorg.cse344_backend.dto;

public record IngredientDto(
        Long   id,
        String name,
        String unit        // gram, adet, ml vb.
) {}
