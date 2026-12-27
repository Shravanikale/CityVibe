package com.cityvibe.service;

import java.util.List;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.cityvibe.dto.*;
import com.cityvibe.entity.City;
import com.cityvibe.exception.*;
import com.cityvibe.repository.CityRepository;
import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class CityServiceImpl implements CityService {
    private final CityRepository repository;
    private final ModelMapper mapper;

    public CityResponse create(CityRequest request) {
        if (repository.existsByNameIgnoreCaseAndStateIgnoreCase(request.getName(), request.getState()))
            throw new DuplicateResourceException("City already exists");
        City city = mapper.map(request, City.class);
        return toResponse(repository.save(city));
    }

    public List<CityResponse> getAll() {
        return repository.findByActiveTrue().stream().map(this::toResponse).toList();
    }

    public CityResponse getById(Long id) {
        return toResponse(find(id));
    }

    public CityResponse update(Long id, CityRequest request) {
        City city = find(id);
        mapper.map(request, city);
        return toResponse(city);
    }

    public void delete(Long id) {
        find(id).setActive(false); // soft delete
    }

    private City find(Long id) {
        return repository.findById(id).filter(City::isActive)
                .orElseThrow(() -> new ResourceNotFoundException("City not found: " + id));
    }

    private CityResponse toResponse(City city) {
        return mapper.map(city, CityResponse.class);
    }
}