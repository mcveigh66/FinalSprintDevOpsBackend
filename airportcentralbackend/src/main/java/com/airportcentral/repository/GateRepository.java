
package com.airportcentral.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.airportcentral.entity.Gate;

public interface GateRepository extends JpaRepository<Gate, Long> {
}

