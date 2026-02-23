package com.yourorg.cse344_backend.dto;

import com.yourorg.cse344_backend.entity.DietType;
import jakarta.validation.constraints.*;
import java.util.List;

public record RecipeDto(
        Long id,

        @NotBlank @Size(max = 120)
        String  title,

        @Min(1)            // hazırlık süresi dk
        int     prepMinutes,

        @Min(1)
        int     totalCalories,

        @NotNull
        DietType dietType,

        @Size(min = 1)     // en az 1 malzeme
        List<IngredientDto> ingredients
) {}
