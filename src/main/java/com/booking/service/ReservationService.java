package com.booking.service;

import java.math.BigDecimal;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.booking.entity.Reservation;
import com.booking.entity.ReservationStatus;
import com.booking.repository.ReservationRepository;

@Service
public class ReservationService {

    private final ReservationRepository repo;

    public ReservationService(ReservationRepository repo){
        this.repo=repo;
    }

    public Reservation save(Reservation reservation){
        return repo.save(reservation);
    }

    public Page<Reservation> getAll(
            ReservationStatus status,
            BigDecimal min,
            BigDecimal max,
            Pageable pageable){

        if(status!=null) {
			return repo.findByStatus(status,pageable);
		}

        if(min!=null && max!=null) {
			return repo.findByPriceBetween(min,max,pageable);
		}

        return repo.findAll(pageable);
    }

    public void delete(Long id){
        repo.deleteById(id);
    }
}