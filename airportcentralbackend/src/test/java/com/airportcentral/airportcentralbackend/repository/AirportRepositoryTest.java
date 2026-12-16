package com.airportcentral.airportcentralbackend.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import com.airportcentral.airportcentralbackend.entity.Airport;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class AirportRepositoryTest {

    @Autowired
    private AirportRepository airportRepository;

    @Test
    void shouldSaveAndFindAirport() {

        Airport airport = new Airport();
        airport.setName("Test Airport");
        airport.setCode("TST");
        airport.setCity("Test City");
        airport.setCountry("Canada");

        Airport savedAirport = airportRepository.save(airport);

        assertNotNull(savedAirport.getId());
        assertEquals("Test Airport", savedAirport.getName());
        assertEquals("TST", savedAirport.getCode());
    }

    @Test
    void shouldFindAirportByCode() {

            Airport airport = new Airport();
            airport.setName("St. John's International Airport");
            airport.setCode("TST2");
            airport.setCity("St. John's");
            airport.setCountry("Canada");

            airportRepository.save(airport);

            Airport foundAirport = airportRepository.findAll()
                    .stream()
                    .filter(a -> a.getCode().equals("TST2"))
                    .findFirst()
                    .orElse(null);

            assertNotNull(foundAirport);
            assertEquals("TST2", foundAirport.getCode());
        }
}

