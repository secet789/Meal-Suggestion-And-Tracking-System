package com.yourorg.cse344_backend.controller;

import com.yourorg.cse344_backend.dto.RecipeDto;
import com.yourorg.cse344_backend.mapper.RecipeMapper;
import com.yourorg.cse344_backend.service.RecipeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.yourorg.cse344_backend.dto.RecipeDto;
import java.util.List;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestParam;
@RestController @RequiredArgsConstructor
@RequestMapping("/recipes")
public class RecipeController {

    private final RecipeService service;
    private final RecipeMapper mapper;

    @GetMapping
    public List<RecipeDto> all(){
        return service.findAll().stream().map(mapper::toDto).toList();
    }

    @GetMapping("/{id:[0-9]+}")
    public RecipeDto one(@PathVariable Long id){
        return mapper.toDto(service.get(id));
    }
    @GetMapping("/suggest")                             // ← BU SATIRI EKLE
    public List<RecipeDto> suggest(@RequestParam("ings") List<Long> ingIds){
        return service.suggest(ingIds).stream()
                .map(mapper::toDto)
                .toList();
    }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public RecipeDto create(@Valid @RequestBody RecipeDto dto){
        return mapper.toDto(service.create(mapper.toEntity(dto)));
    }

    @PutMapping("/{id}")
    public RecipeDto update(@PathVariable Long id,@Valid @RequestBody RecipeDto dto){
        return mapper.toDto(service.update(id, mapper.toEntity(dto)));
    }

    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id){ service.delete(id); }
}
