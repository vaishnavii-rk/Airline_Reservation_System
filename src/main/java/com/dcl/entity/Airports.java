package com.dcl.entity;

import java.time.LocalDateTime;
import java.util.List;

import com.dcl.entity.enums.Role;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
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
public class Airports {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer airport_Id;
	
	@Column(nullable=false)
	private String airport_name;
	
	@Column(unique=true , nullable=false)
	private String airport_code;
	
	@Column(nullable = false)
	private String city;
	
	@Column(nullable = false)
	private String country;
	
	@OneToMany(mappedBy = "sourceAirport")
	private List<Flights> departingFlights;

	@OneToMany(mappedBy = "destinationAirport")
	private List<Flights> arrivingFlights;


}
