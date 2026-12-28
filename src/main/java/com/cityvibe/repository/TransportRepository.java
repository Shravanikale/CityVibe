package com.cityvibe.repository;

import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import com.cityvibe.entity.*;

public interface TransportRepository extends JpaRepository<Transport, Long> {
    @Query("""
        select t from Transport t
        where t.active = true
          and (:fromCityId is null or t.fromCity.id = :fromCityId)
          and (:toCityId is null or t.toCity.id = :toCityId)
          and (:type is null or t.transportType = :type)
        """)
    Page<Transport> search(@Param("fromCityId") Long fromCityId, @Param("toCityId") Long toCityId,
            @Param("type") TransportType type, Pageable pageable);
}