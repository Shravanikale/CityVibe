package com.cityvibe.controller;

import java.security.Principal;
import org.springframework.data.domain.*;
import org.springframework.data.web.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.cityvibe.dto.*;
import com.cityvibe.entity.Category;
import com.cityvibe.service.EventService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/events")
@RequiredArgsConstructor
public class EventController {
    private final EventService service;

    @GetMapping
    public PagedModel<EventResponse> search(@RequestParam(required = false) Long cityId,
            @RequestParam(required = false) Category category,
            @RequestParam(required = false) String title,
            @PageableDefault(size = 10, sort = "startTime") Pageable page) {
        return new PagedModel<>(service.search(cityId, category, title, page));
    }

    @GetMapping("/{id}")
    public EventResponse getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EventResponse create(@Valid @RequestBody EventRequest r, Principal p) {
        return service.create(r, p.getName());
    }

    @PutMapping("/{id}")
    public EventResponse update(@PathVariable Long id, @Valid @RequestBody EventRequest r, Principal p) {
        return service.update(id, r, p.getName());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id, Principal p) {
        service.delete(id, p.getName());
    }
}