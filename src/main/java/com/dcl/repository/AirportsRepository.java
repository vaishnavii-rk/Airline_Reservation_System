package com.dcl.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dcl.entity.Airports;
@Repository
public interface AirportsRepository extends JpaRepository<Airports, Integer> {

}
