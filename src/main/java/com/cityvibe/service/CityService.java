package com.cityvibe.service;

import java.util.List;
import com.cityvibe.dto.*;

public interface CityService {
    CityResponse create(CityRequest request);
    List<CityResponse> getAll();
    CityResponse getById(Long id);
    CityResponse update(Long id, CityRequest request);
    void delete(Long id);
}