package com.dcl.entity;

import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;

import com.dcl.entity.enums.BookingStatus;
import com.dcl.entity.enums.Role;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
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
public class Booking {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	private Integer booking_Id;
	
	@Column(unique=true,nullable = false)
	private String bReference;
	
	@Enumerated(EnumType.STRING)
//	@Column(nullable = false)
	private BookingStatus bookingStatus=BookingStatus.PENDING;
	
	@CreationTimestamp
	@Column(updatable = false)
	private LocalDateTime bookingDate;
	
	@Column(nullable = false)
	private Double booking_amount;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="user_Id",nullable=false)
	private User user;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="flight_Id",nullable=false)
	private Flights flight;
	
	@OneToMany(mappedBy="booking")
	private List<Passengers> passenger;
	
	@OneToMany(mappedBy="booking")
	private List<Booking_Seats> bookingSeats;
	
	@OneToOne(mappedBy="booking", fetch=FetchType.LAZY)
	private Payments payment;
	
}
