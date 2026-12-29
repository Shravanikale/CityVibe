package com.cityvibe.repository;

import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import com.cityvibe.entity.*;

public interface EventRepository extends JpaRepository<Event, Long> {
    @Query("""
        select e from Event e
        where e.status = :status
          and (:cityId is null or e.city.id = :cityId)
          and (:category is null or e.category = :category)
          and (:title is null or lower(e.title) like lower(concat('%', :title, '%')))
        """)
    Page<Event> search(@Param("status") Status status, @Param("cityId") Long cityId,
            @Param("category") Category category, @Param("title") String title, Pageable pageable);
}