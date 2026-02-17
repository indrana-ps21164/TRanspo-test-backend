package com.Transpo.transpo.repository;

import com.Transpo.transpo.model.BusRating;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface BusRatingRepository extends JpaRepository<BusRating, Long> {

    List<BusRating> findByBusIdOrderByCreatedAtDesc(Long busId);

    boolean existsByUsernameAndScheduleId(String username, Long scheduleId);

    @Query("SELECT COALESCE(AVG(br.rating), 0) FROM BusRating br WHERE br.bus.id = :busId")
    Double averageForBus(@Param("busId") Long busId);
}
