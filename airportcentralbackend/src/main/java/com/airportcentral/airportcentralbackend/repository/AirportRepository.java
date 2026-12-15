
package com.airportcentral.airportcentralbackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.airportcentral.airportcentralbackend.entity.Airport;

public interface AirportRepository extends JpaRepository<Airport, Long> {
}

