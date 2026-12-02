package com.dcl.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dcl.entity.Airlines;
@Repository
public interface AirlinesRepository extends JpaRepository<Airlines, Integer> {

}
