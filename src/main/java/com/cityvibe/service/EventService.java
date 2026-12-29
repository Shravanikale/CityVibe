package com.cityvibe.service;

import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import com.cityvibe.dto.*;
import com.cityvibe.entity.*;
import com.cityvibe.exception.ResourceNotFoundException;
import com.cityvibe.repository.*;
import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class EventService {
    private final EventRepository events;
    private final CityRepository cities;
    private final UserRepository users;

    public Page<EventResponse> search(Long cityId, Category category, String title, Pageable page) {
        return events.search(Status.PUBLISHED, cityId, category, title, page).map(this::toResponse);
    }

    public EventResponse getById(Long id) {
        return toResponse(find(id));
    }

    public EventResponse create(EventRequest r, String email) {
        Event e = new Event();
        e.setOrganizer(user(email));
        apply(e, r);
        return toResponse(events.save(e));
    }

    public EventResponse update(Long id, EventRequest r, String email) {
        Event e = findOwned(id, email);
        apply(e, r);
        return toResponse(e);
    }

    public void delete(Long id, String email) {
        findOwned(id, email).setStatus(Status.CANCELLED);
    }

    private void apply(Event e, EventRequest r) {
        if (!r.endTime().isAfter(r.startTime()))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "End time must be after start time");
        int sold = e.getTotalSeats() - e.getAvailableSeats();
        if (r.totalSeats() < sold)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Total seats is less than seats sold");
        e.setCity(cities.findById(r.cityId()).filter(City::isActive)
                .orElseThrow(() -> new ResourceNotFoundException("City not found")));
        e.setTitle(r.title());
        e.setCategory(r.category());
        e.setDescription(r.description());
        e.setVenueName(r.venueName());
        e.setAddress(r.address());
        e.setLatitude(r.latitude());
        e.setLongitude(r.longitude());
        e.setStartTime(r.startTime());
        e.setEndTime(r.endTime());
        e.setTicketPrice(r.ticketPrice());
        e.setTotalSeats(r.totalSeats());
        e.setAvailableSeats(r.totalSeats() - sold);
    }

    private Event find(Long id) {
        return events.findById(id).filter(e -> e.getStatus() == Status.PUBLISHED)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found: " + id));
    }

    private User user(String email) {
        return users.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }

    private Event findOwned(Long id, String email) {
        Event e = find(id);
        User u = user(email);
        if (u.getRole() != Role.ADMIN && !e.getOrganizer().getId().equals(u.getId()))
            throw new AccessDeniedException("Not your event");
        return e;
    }

    private EventResponse toResponse(Event e) {
        return new EventResponse(e.getId(), e.getTitle(), e.getCategory(), e.getDescription(),
                e.getCity().getName(), e.getOrganizer().getFullName(), e.getVenueName(),
                e.getAddress(), e.getLatitude(), e.getLongitude(), e.getStartTime(),
                e.getEndTime(), e.getTicketPrice(), e.getAvailableSeats(), e.getStatus());
    }
}