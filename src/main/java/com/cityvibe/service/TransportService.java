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
public class TransportService {
    private final TransportRepository transports;
    private final CityRepository cities;
    private final UserRepository users;

    public Page<TransportResponse> search(Long from, Long to, TransportType type, Pageable page) {
        return transports.search(from, to, type, page).map(this::toResponse);
    }

    public TransportResponse getById(Long id) {
        return toResponse(find(id));
    }

    public TransportResponse create(TransportRequest r, String email) {
        Transport t = new Transport();
        t.setProvider(user(email));
        apply(t, r);
        return toResponse(transports.save(t));
    }

    public TransportResponse update(Long id, TransportRequest r, String email) {
        Transport t = findOwned(id, email);
        apply(t, r);
        return toResponse(t);
    }

    public void delete(Long id, String email) {
        findOwned(id, email).setActive(false);
    }

    private void apply(Transport t, TransportRequest r) {
        if (r.departureTime() != null && r.arrivalTime() != null
                && !r.arrivalTime().isAfter(r.departureTime()))
            throw badRequest("Arrival must be after departure");
        int sold = t.getTotalSeats() - t.getAvailableSeats();
        if (r.totalSeats() < sold)
            throw badRequest("Total seats is less than seats sold");
        t.setTransportType(r.transportType());
        t.setOperatorName(r.operatorName());
        t.setFromCity(city(r.fromCityId()));
        t.setToCity(r.toCityId() == null ? null : city(r.toCityId()));
        t.setPickupLatitude(r.pickupLatitude());
        t.setPickupLongitude(r.pickupLongitude());
        t.setDepartureTime(r.departureTime());
        t.setArrivalTime(r.arrivalTime());
        t.setPrice(r.price());
        t.setTotalSeats(r.totalSeats());
        t.setAvailableSeats(r.totalSeats() - sold);
    }

    private ResponseStatusException badRequest(String message) {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, message);
    }

    private City city(Long id) {
        return cities.findById(id).filter(City::isActive)
                .orElseThrow(() -> new ResourceNotFoundException("City not found: " + id));
    }

    private Transport find(Long id) {
        return transports.findById(id).filter(Transport::isActive)
                .orElseThrow(() -> new ResourceNotFoundException("Transport not found: " + id));
    }

    private User user(String email) {
        return users.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }

    private Transport findOwned(Long id, String email) {
        Transport t = find(id);
        User u = user(email);
        if (u.getRole() != Role.ADMIN && !t.getProvider().getId().equals(u.getId()))
            throw new AccessDeniedException("Not your transport");
        return t;
    }

    private TransportResponse toResponse(Transport t) {
        return new TransportResponse(t.getId(), t.getTransportType(), t.getOperatorName(),
                t.getFromCity().getName(), t.getToCity() == null ? null : t.getToCity().getName(),
                t.getPickupLatitude(), t.getPickupLongitude(), t.getDepartureTime(),
                t.getArrivalTime(), t.getPrice(), t.getAvailableSeats());
    }
}