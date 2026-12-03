package com.dcl.entity;

import java.time.LocalDateTime;
import java.util.List;

import com.dcl.entity.enums.FlightStatus;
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
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Flights {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer flight_Id;

	@Column(nullable = false)
	private String flight_number;
	
	@Column(nullable = false)
	private LocalDateTime departureTime;
	
	@Column(nullable = false)
	private LocalDateTime arrivalTime;
	
	@Enumerated(EnumType.STRING)
	private FlightStatus status=FlightStatus.SCHEDULED;
	
	@Column(nullable=false)
	private Double price;
	
	@OneToMany(mappedBy="flight")
	private List<Booking> booking;
	
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="airline_Id", nullable = false)
	private Airlines airline;
	
	@OneToMany(mappedBy="flight")
	private List<Booking_Seats> bookingSeats;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name = "aircraft_id", nullable = false)
	private Aircraft aircraft;

	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name = "source_airport_id", nullable = false)
	private Airports sourceAirport;

	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name = "destination_airport_id", nullable = false)
	private Airports destinationAirport;
	
	
	
	
	
	
}
