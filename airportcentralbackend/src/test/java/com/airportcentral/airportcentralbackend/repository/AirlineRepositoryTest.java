package com.airportcentral.airportcentralbackend.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import com.airportcentral.airportcentralbackend.entity.Airline;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class AirlineRepositoryTest {

    @Autowired
    private AirlineRepository airlineRepository;

    @Test
    void shouldSaveAirline() {

        Airline airline = new Airline();
        airline.setName("Test Airline");
        airline.setCode("TA");
        airline.setCountry("Canada");

        Airline savedAirline = airlineRepository.save(airline);

        assertNotNull(savedAirline.getId());
        assertEquals("Test Airline", savedAirline.getName());
        assertEquals("TA", savedAirline.getCode());
    }
}
