
package com.airportcentral.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.airportcentral.entity.Aircraft;

public interface AircraftRepository extends JpaRepository<Aircraft, Long> {
}
