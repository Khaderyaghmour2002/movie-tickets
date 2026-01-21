package com.example.movietickets.showtime;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;

public interface ShowtimeRepository extends JpaRepository<Showtime, Long> {

    // Overlap rule: start < otherEnd AND end > otherStart
    @Query("""
        select (count(s) > 0) from Showtime s
        where s.theater = :theater
          and s.startTime < :endTime
          and s.endTime > :startTime
          and (:excludeId is null or s.id <> :excludeId)
    """)
    boolean existsOverlap(
            @Param("theater") String theater,
            @Param("startTime") LocalDateTime startTime,
            @Param("endTime") LocalDateTime endTime,
            @Param("excludeId") Long excludeId
    );
}
