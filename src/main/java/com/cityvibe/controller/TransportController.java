package com.cityvibe.controller;

import java.security.Principal;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.*;
import org.springframework.data.web.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.cityvibe.dto.*;
import com.cityvibe.entity.TransportType;
import com.cityvibe.service.TransportService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/transports")
@RequiredArgsConstructor
public class TransportController {
    private final TransportService service;

    @GetMapping
    public PagedModel<TransportResponse> search(@RequestParam(required = false) Long fromCityId,
            @RequestParam(required = false) Long toCityId,
            @RequestParam(required = false) TransportType type,
            @ParameterObject @PageableDefault(size = 10, sort = "price") Pageable page) {
        return new PagedModel<>(service.search(fromCityId, toCityId, type, page));
    }

    @GetMapping("/{id}")
    public TransportResponse getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TransportResponse create(@Valid @RequestBody TransportRequest r, Principal p) {
        return service.create(r, p.getName());
    }

    @PutMapping("/{id}")
    public TransportResponse update(@PathVariable Long id, @Valid @RequestBody TransportRequest r, Principal p) {
        return service.update(id, r, p.getName());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id, Principal p) {
        service.delete(id, p.getName());
    }
}