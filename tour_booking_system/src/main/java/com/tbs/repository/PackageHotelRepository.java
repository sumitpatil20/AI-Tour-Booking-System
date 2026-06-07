package com.tbs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tbs.entities.PackageHotel;

@Repository
public interface PackageHotelRepository extends JpaRepository<PackageHotel, Long> {

	

}
