package com.dcl.entity;

import java.time.LocalDateTime;
import java.util.List;

import com.dcl.entity.enums.Role;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
public class Passengers {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	private Integer passenger_Id;
	@Column(nullable = false)
	private String passengerName;
	
	@Column(nullable = false)
	private Integer age;
	
	@Column(nullable = false)
	private String gender;
	
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="booking_Id", nullable = false)
	private Booking booking;
	
	@OneToMany(mappedBy="passenger")
	private List<Booking_Seats> bookingSeats;
}
