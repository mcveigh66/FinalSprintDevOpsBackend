
package com.airportcentral.airportcentralbackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.airportcentral.airportcentralbackend.entity.Airline;

public interface AirlineRepository extends JpaRepository<Airline, Long> {
}

