
package com.airportcentral.airportcentralbackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.airportcentral.airportcentralbackend.entity.Gate;

public interface GateRepository extends JpaRepository<Gate, Long> {
}

