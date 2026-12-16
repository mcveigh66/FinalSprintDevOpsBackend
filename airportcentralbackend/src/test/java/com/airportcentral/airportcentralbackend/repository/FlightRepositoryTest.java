
package com.airportcentral.airportcentralbackend.repository;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import com.airportcentral.airportcentralbackend.entity.Aircraft;
import com.airportcentral.airportcentralbackend.entity.Airline;
import com.airportcentral.airportcentralbackend.entity.Airport;
import com.airportcentral.airportcentralbackend.entity.Flight;
import com.airportcentral.airportcentralbackend.entity.Gate;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class FlightRepositoryTest {

    @Autowired
    private FlightRepository flightRepository;

    @Autowired
    private AirlineRepository airlineRepository;

    @Autowired
    private AircraftRepository aircraftRepository;

    @Autowired
    private AirportRepository airportRepository;

    @Autowired
    private GateRepository gateRepository;

    @Test
    void shouldSaveFlight() {

        Airline airline = new Airline();
        airline.setName("Test Airline");
        airline.setCode("FLTA");
        airline.setCountry("Canada");
        Airline savedAirline = airlineRepository.save(airline);

        Aircraft aircraft = new Aircraft();
        aircraft.setModel("Boeing 737");
        aircraft.setRegistration("FLTEST-123");
        aircraft.setCapacity(189);
        aircraft.setAirline(savedAirline);
        Aircraft savedAircraft = aircraftRepository.save(aircraft);

        Airport departureAirport = new Airport();
        departureAirport.setName("Departure Airport");
        departureAirport.setCode("DPT");
        departureAirport.setCity("St. John's");
        departureAirport.setCountry("Canada");
        Airport savedDeparture = airportRepository.save(departureAirport);

        Airport arrivalAirport = new Airport();
        arrivalAirport.setName("Arrival Airport");
        arrivalAirport.setCode("ARR");
        arrivalAirport.setCity("Toronto");
        arrivalAirport.setCountry("Canada");
        Airport savedArrival = airportRepository.save(arrivalAirport);

        Gate gate = new Gate();
        gate.setGateNumber("F5");
        gate.setTerminal("Main Terminal");
        gate.setStatus("Available");
        gate.setAirport(savedDeparture);
        Gate savedGate = gateRepository.save(gate);

        Flight flight = new Flight();
        flight.setFlightNumber("FLTEST01");
        flight.setAirline(savedAirline);
        flight.setAircraft(savedAircraft);
        flight.setDepartureAirport(savedDeparture);
        flight.setArrivalAirport(savedArrival);
        flight.setGate(savedGate);
        flight.setDepartureTime(LocalDateTime.of(2026, 12, 20, 10, 30));
        flight.setStatus("On Time");

        Flight savedFlight = flightRepository.save(flight);

        assertNotNull(savedFlight.getId());
        assertEquals("FLTEST01", savedFlight.getFlightNumber());
        assertEquals("On Time", savedFlight.getStatus());
        assertEquals("Test Airline", savedFlight.getAirline().getName());
        assertEquals("Departure Airport",
                savedFlight.getDepartureAirport().getName());
    }
}

