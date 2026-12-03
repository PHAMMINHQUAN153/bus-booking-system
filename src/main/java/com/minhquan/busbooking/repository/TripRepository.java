package com.minhquan.busbooking.repository;

import com.minhquan.busbooking.entity.Trip;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface TripRepository extends JpaRepository<Trip, Long> {

    List<Trip> findByBusIdAndDepartureTimeBetween(Long busId, LocalDateTime from, LocalDateTime to);
}