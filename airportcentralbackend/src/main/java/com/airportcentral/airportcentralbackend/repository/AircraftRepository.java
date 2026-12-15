
package com.airportcentral.airportcentralbackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.airportcentral.airportcentralbackend.entity.Aircraft;

public interface AircraftRepository extends JpaRepository<Aircraft, Long> {
}
