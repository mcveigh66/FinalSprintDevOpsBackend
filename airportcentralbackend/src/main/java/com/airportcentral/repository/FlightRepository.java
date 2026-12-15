
package com.airportcentral.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.airportcentral.entity.Flight;

public interface FlightRepository extends JpaRepository<Flight, Long> {
}
