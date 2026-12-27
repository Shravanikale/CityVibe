package com.cityvibe.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.cityvibe.entity.City;

public interface CityRepository extends JpaRepository<City, Long> {
    List<City> findByActiveTrue();
    boolean existsByNameIgnoreCaseAndStateIgnoreCase(String name, String state);
}