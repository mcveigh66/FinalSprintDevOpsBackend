
package com.airportcentral.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.airportcentral.entity.Airport;

public interface AirportRepository extends JpaRepository<Airport, Long> {
}

