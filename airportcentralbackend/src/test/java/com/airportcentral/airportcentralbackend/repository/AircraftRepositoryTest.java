package com.airportcentral.airportcentralbackend.repository;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import com.airportcentral.airportcentralbackend.entity.Aircraft;
import com.airportcentral.airportcentralbackend.entity.Airline;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class AircraftRepositoryTest {

    @Autowired
    private AircraftRepository aircraftRepository;

    @Autowired
    private AirlineRepository airlineRepository;

    @Test
    void shouldSaveAircraft() {

        Airline airline = new Airline();
        airline.setName("Test Airline");
        airline.setCode("TAL");
        airline.setCountry("Canada");

        Airline savedAirline = airlineRepository.save(airline);

        Aircraft aircraft = new Aircraft();
        aircraft.setModel("Boeing 737");
        aircraft.setRegistration("TEST-123");
        aircraft.setCapacity(189);
        aircraft.setAirline(savedAirline);

        Aircraft savedAircraft = aircraftRepository.save(aircraft);

        assertNotNull(savedAircraft.getId());
        assertEquals("Boeing 737", savedAircraft.getModel());
        assertEquals("TEST-123", savedAircraft.getRegistration());
        assertEquals("Test Airline", savedAircraft.getAirline().getName());
    }
}