package com.dcl.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dcl.entity.Payments;
@Repository
public interface PaymentsRepository extends JpaRepository<Payments, Integer> {

}
