package com.dcl.entity;

import java.time.LocalDateTime;

import com.dcl.entity.enums.Role;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(
	    name = "booking_seats",
	    uniqueConstraints = {
	        @UniqueConstraint(
	            columnNames = {"flight_id", "seat_id"}
	        )
	    }
	)
public class Booking_Seats {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	private Integer bookingSeat_Id;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="booking_Id", nullable = false)
	private Booking booking;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="seat_Id", nullable = false)
	private Aircraft_seats aircraftSeat;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name = "passenger_id", nullable = false)
	private Passengers passenger;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name = "flight_id", nullable = false)
	private Flights flight;
	
}
