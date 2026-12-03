package com.dcl.entity;

import java.util.List;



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
public class Airlines {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	private Integer airline_Id;

	@Column(nullable=false)
	private String airline_name;
	
	@Column(unique=true,nullable=false)
	private String airline_code;
	
	
	@OneToMany(mappedBy="airline")
	private List<Aircraft> aircraft;
	
	@OneToMany(mappedBy="airline")
	private List<Flights> flights;
}
