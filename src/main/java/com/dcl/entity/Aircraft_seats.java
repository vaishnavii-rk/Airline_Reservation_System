package com.dcl.entity;

import java.time.LocalDateTime;
import java.util.List;

import com.dcl.entity.enums.Role;
import com.dcl.entity.enums.SeatClass;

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
	    name = "aircraft_seats",
	    uniqueConstraints = {
	        @UniqueConstraint(
	            columnNames = {"aircraft_id", "seat_number"}
	        )
	    }
	)
public class Aircraft_seats {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer seat_Id;
	
	@Column(nullable=false)
	private String seat_number;
	
	@Column(nullable=false)
	@Enumerated(EnumType.STRING)
	private SeatClass seatClass;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="aircraft_Id")
	private Aircraft aircraft;
	
	@OneToMany(mappedBy="aircraftSeat")
	private List<Booking_Seats> bookingSeats;
	
}
