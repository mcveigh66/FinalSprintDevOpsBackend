
package com.airportcentral.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.airportcentral.entity.Airline;

public interface AirlineRepository extends JpaRepository<Airline, Long> {
}

