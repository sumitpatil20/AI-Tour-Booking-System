package com.tbs.entities;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name="destinations")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString(callSuper = true , exclude= {"bestSeason","packages"})
public class Destination extends BaseEntity {

	@Column(name="destination_name" , nullable=false)
	private String destinationName;
	
	private String country;
	
	private String state;
	
	private String city;
	
	private String description;
	
	@Column(name="best_season")
	private String bestSeason;
	
	@OneToMany(mappedBy = "destination", fetch = FetchType.LAZY)
	List<TourPackage> packages;
}
