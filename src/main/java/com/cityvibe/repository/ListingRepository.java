package com.cityvibe.repository;

import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import com.cityvibe.entity.*;

public interface ListingRepository extends JpaRepository<Listing, Long> {
    @Query("""
        select l from Listing l
        where l.active = true
          and (:cityId is null or l.city.id = :cityId)
          and (:type is null or l.listingType = :type)
          and (:name is null or lower(l.name) like lower(concat('%', :name, '%')))
        """)
    Page<Listing> search(@Param("cityId") Long cityId, @Param("type") ListingType type,
            @Param("name") String name, Pageable pageable);
}