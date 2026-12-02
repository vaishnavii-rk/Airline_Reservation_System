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
public class Aircraft {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	private Integer aircraft_Id;
	
	@Column(nullable = false)
	private String aircraft_model;
	
	@Column(nullable = false)
	private Integer total_seats;
	
	@OneToMany(mappedBy="aircraft")
	private List<Aircraft_seats> aircraftSeats;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="airline_Id",nullable=false)
	private Airlines airline;
	
	@OneToMany(mappedBy="aircraft")
	private List<Flights> flight;
	
	
}
