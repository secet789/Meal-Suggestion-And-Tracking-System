package com.yourorg.cse344_backend.controller;

import com.yourorg.cse344_backend.dto.IngredientDto;
import com.yourorg.cse344_backend.mapper.RecipeMapper;
import com.yourorg.cse344_backend.service.IngredientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ingredients")
@RequiredArgsConstructor
public class IngredientController {

    private final IngredientService service;
    private final RecipeMapper      mapper;   // Ingredient dönüşümleri de var

    /* ---------- READ ---------- */
    @GetMapping
    public List<IngredientDto> all(){
        return service.findAll().stream().map(mapper::toDto).toList();
    }

    @GetMapping("/{id:[0-9]+}")
    public IngredientDto one(@PathVariable Long id){
        return mapper.toDto(service.get(id));
    }

    /* ---------- WRITE ---------- */
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public IngredientDto create(@Valid @RequestBody IngredientDto dto){
        return mapper.toDto(service.create(mapper.toEntity(dto)));
    }

    @PutMapping("/{id:[0-9]+}")
    public IngredientDto update(@PathVariable Long id,
                                @Valid @RequestBody IngredientDto dto){
        return mapper.toDto(service.update(id, mapper.toEntity(dto)));
    }

    @DeleteMapping("/{id:[0-9]+}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id){
        service.delete(id);
    }
}
