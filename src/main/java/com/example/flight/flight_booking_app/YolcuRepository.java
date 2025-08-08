package com.example.flight.flight_booking_app;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface YolcuRepository extends JpaRepository<Yolcu, Long> {
}