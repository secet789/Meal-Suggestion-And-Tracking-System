package com.yourorg.cse344_backend.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.stream.Collectors;

import java.util.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiError validation(MethodArgumentNotValidException ex){

        Map<String, List<String>> errs = ex.getFieldErrors().stream()
                .collect(Collectors.groupingBy(
                        f -> f.getField(),
                        LinkedHashMap::new,                     // ekledik: sıralamayı korur
                        Collectors.mapping(
                                f -> Objects.requireNonNullElse(f.getDefaultMessage(), "invalid"),
                                Collectors.toList())
                ));

        return new ApiError("VALIDATION_ERROR", errs);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ApiError notFound(IllegalArgumentException ex){
        return new ApiError("NOT_FOUND", Map.of("message", ex.getMessage()));
    }
}
