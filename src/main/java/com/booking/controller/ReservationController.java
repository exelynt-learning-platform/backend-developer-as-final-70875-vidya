package com.booking.controller;

import java.math.BigDecimal;
import org.springframework.data.domain.*;
import org.springframework.web.bind.annotation.*;
import com.booking.entity.*;
import com.booking.service.ReservationService;

@RestController
@RequestMapping("/reservations")
public class ReservationController {

    private final ReservationService service;

    public ReservationController(ReservationService service) {
        this.service = service;
    }

    @PostMapping
    public Reservation save(@RequestBody Reservation reservation) {
        return service.save(reservation);
    }

    @GetMapping
    public Page<Reservation> getAll(
            @RequestParam(required = false) ReservationStatus status,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sort) {

        Pageable pageable = PageRequest.of(page, size, Sort.by(sort));
        return service.getAll(status, minPrice, maxPrice, pageable);
    }
}