package com.booking.repository;

import java.math.BigDecimal;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.booking.entity.Reservation;
import com.booking.entity.ReservationStatus;

public interface ReservationRepository extends JpaRepository<Reservation,Long>{

    Page<Reservation> findByStatus(
            ReservationStatus status,
            Pageable pageable);

    Page<Reservation> findByPriceBetween(
            BigDecimal min,
            BigDecimal max,
            Pageable pageable);
}