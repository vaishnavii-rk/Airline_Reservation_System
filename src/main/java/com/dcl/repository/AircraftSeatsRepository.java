package com.dcl.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dcl.entity.Aircraft_seats;
@Repository
public interface AircraftSeatsRepository extends JpaRepository<Aircraft_seats, Integer> {

}
