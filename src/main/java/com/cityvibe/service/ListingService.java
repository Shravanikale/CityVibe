package com.cityvibe.service;

import org.springframework.data.domain.*;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.cityvibe.dto.*;
import com.cityvibe.entity.*;
import com.cityvibe.exception.ResourceNotFoundException;
import com.cityvibe.repository.*;
import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class ListingService {
    private final ListingRepository listings;
    private final CityRepository cities;
    private final UserRepository users;

    public Page<ListingResponse> search(Long cityId, ListingType type, String name, Pageable page) {
        return listings.search(cityId, type, name, page).map(this::toResponse);
    }

    public ListingResponse getById(Long id) {
        return toResponse(find(id));
    }

    public ListingResponse create(ListingRequest r, String email) {
        Listing l = new Listing();
        l.setOwner(user(email));
        apply(l, r);
        return toResponse(listings.save(l));
    }

    public ListingResponse update(Long id, ListingRequest r, String email) {
        Listing l = findOwned(id, email);
        apply(l, r);
        return toResponse(l);
    }

    public void delete(Long id, String email) {
        findOwned(id, email).setActive(false);
    }

    private void apply(Listing l, ListingRequest r) {
        l.setCity(cities.findById(r.cityId()).filter(City::isActive)
                .orElseThrow(() -> new ResourceNotFoundException("City not found")));
        l.setListingType(r.listingType());
        l.setName(r.name());
        l.setDescription(r.description());
        l.setAddress(r.address());
        l.setLatitude(r.latitude());
        l.setLongitude(r.longitude());
        l.setPrice(r.price());
        l.setTotalUnits(r.totalUnits());
        l.setAvailableUnits(r.totalUnits()); // revisit when bookings are added
    }

    private Listing find(Long id) {
        return listings.findById(id).filter(Listing::isActive)
                .orElseThrow(() -> new ResourceNotFoundException("Listing not found: " + id));
    }

    private User user(String email) {
        return users.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }

    private Listing findOwned(Long id, String email) {
        Listing l = find(id);
        User u = user(email);
        if (u.getRole() != Role.ADMIN && !l.getOwner().getId().equals(u.getId()))
            throw new AccessDeniedException("Not your listing");
        return l;
    }

    private ListingResponse toResponse(Listing l) {
        return new ListingResponse(l.getId(), l.getName(), l.getListingType(), l.getDescription(),
                l.getCity().getName(), l.getAddress(), l.getLatitude(), l.getLongitude(),
                l.getPrice(), l.getTotalUnits());
    }
}