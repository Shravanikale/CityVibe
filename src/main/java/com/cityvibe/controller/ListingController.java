package com.cityvibe.controller;

import java.security.Principal;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.*;
import org.springframework.data.web.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.cityvibe.dto.*;
import com.cityvibe.entity.ListingType;
import com.cityvibe.service.ListingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/listings")
@RequiredArgsConstructor
public class ListingController {
    private final ListingService service;

    @GetMapping
    public PagedModel<ListingResponse> search(@RequestParam(required = false) Long cityId,
            @RequestParam(required = false) ListingType type,
            @RequestParam(required = false) String name,
            @ParameterObject @PageableDefault(size = 10, sort = "name") Pageable page) {
        return new PagedModel<>(service.search(cityId, type, name, page));
    }

    @GetMapping("/{id}")
    public ListingResponse getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ListingResponse create(@Valid @RequestBody ListingRequest r, Principal p) {
        return service.create(r, p.getName());
    }

    @PutMapping("/{id}")
    public ListingResponse update(@PathVariable Long id, @Valid @RequestBody ListingRequest r, Principal p) {
        return service.update(id, r, p.getName());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id, Principal p) {
        service.delete(id, p.getName());
    }
}