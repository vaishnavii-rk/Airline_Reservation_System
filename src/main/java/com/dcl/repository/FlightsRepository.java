package com.dcl.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dcl.entity.Flights;
@Repository
public interface FlightsRepository extends JpaRepository<Flights, Integer> {

}
