
package com.airportcentral.airportcentralbackend.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import com.airportcentral.airportcentralbackend.entity.Airport;
import com.airportcentral.airportcentralbackend.entity.Gate;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class GateRepositoryTest {

    @Autowired
    private GateRepository gateRepository;

    @Autowired
    private AirportRepository airportRepository;

    @Test
    void shouldSaveGate() {

        Airport airport = new Airport();
        airport.setName("Test Airport");
        airport.setCode("GTA");
        airport.setCity("Test City");
        airport.setCountry("Canada");

        Airport savedAirport = airportRepository.save(airport);

        Gate gate = new Gate();
        gate.setGateNumber("G5");
        gate.setTerminal("Main Terminal");
        gate.setStatus("Available");
        gate.setAirport(savedAirport);

        Gate savedGate = gateRepository.save(gate);

        assertNotNull(savedGate.getId());
        assertEquals("G5", savedGate.getGateNumber());
        assertEquals("Available", savedGate.getStatus());
        assertEquals("Test Airport", savedGate.getAirport().getName());
    }
}

