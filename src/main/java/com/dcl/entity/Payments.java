package com.dcl.entity;

import java.time.LocalDateTime;

import com.dcl.entity.enums.PaymentMethod;
import com.dcl.entity.enums.PaymentStatus;
import com.dcl.entity.enums.Role;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Payments {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	private Integer payment_Id;
	
	@Column(nullable = false)
	private Double amount;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private PaymentMethod paymentMethod;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private PaymentStatus paymentStatus=PaymentStatus.PENDING;
	
	@OneToOne()
	@JoinColumn(name="booking_Id", unique = true, nullable = false)
	private Booking booking;
	
}
