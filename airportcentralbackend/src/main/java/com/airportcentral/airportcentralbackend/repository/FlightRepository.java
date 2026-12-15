
package com.airportcentral.airportcentralbackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.airportcentral.airportcentralbackend.entity.Flight;

public interface FlightRepository extends JpaRepository<Flight, Long> {
}
