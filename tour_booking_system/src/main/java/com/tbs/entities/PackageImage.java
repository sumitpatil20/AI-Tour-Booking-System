package com.tbs.entities;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name="package_images")
@AttributeOverride(name="id",column=@Column(name="package_image_id"))
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PackageImage extends BaseEntity{
	
	@Column(name ="image_url" , length=500 , nullable = false)
	private String imageUrl;
	
	@ManyToOne
	@JoinColumn(name="tour_package_id")
	private TourPackage tourPackage;
}
