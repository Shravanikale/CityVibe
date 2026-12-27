package com.cityvibe.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.cityvibe.dto.*;
import com.cityvibe.service.CityService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/cities")
@CrossOrigin(origins = "http://localhost:5173") // React (Vite)
@RequiredArgsConstructor
public class CityController {
    private final CityService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CityResponse create(@Valid @RequestBody CityRequest request) {
        return service.create(request);
    }

    @GetMapping
    public List<CityResponse> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public CityResponse getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public CityResponse update(@PathVariable Long id, @Valid @RequestBody CityRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}