package com.dcl.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dcl.entity.Booking_Seats;
@Repository
public interface BookingSeatsRepository extends JpaRepository<Booking_Seats, Integer> {

}
