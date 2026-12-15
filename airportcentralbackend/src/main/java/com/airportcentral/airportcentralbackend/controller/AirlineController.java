
package com.airportcentral.airportcentralbackend.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.airportcentral.airportcentralbackend.entity.Airline;
import com.airportcentral.airportcentralbackend.repository.AirlineRepository;

@RestController
@RequestMapping("/api/airlines")
@CrossOrigin(origins = "*")
public class AirlineController {

    private final AirlineRepository airlineRepository;

    public AirlineController(AirlineRepository airlineRepository) {
        this.airlineRepository = airlineRepository;
    }

    @GetMapping
    public List<Airline> getAllAirlines() {
        return airlineRepository.findAll();
    }

    @GetMapping("/{id}")
    public Airline getAirlineById(@PathVariable Long id) {
        return airlineRepository.findById(id).orElseThrow();
    }

    @PostMapping
    public Airline createAirline(@RequestBody Airline airline) {
        return airlineRepository.save(airline);
    }

    @PutMapping("/{id}")
    public Airline updateAirline(@PathVariable Long id,
                                 @RequestBody Airline updatedAirline) {
        Airline airline = airlineRepository.findById(id).orElseThrow();

        airline.setName(updatedAirline.getName());
        airline.setCode(updatedAirline.getCode());
        airline.setCountry(updatedAirline.getCountry());

        return airlineRepository.save(airline);
    }

    @DeleteMapping("/{id}")
    public void deleteAirline(@PathVariable Long id) {
        airlineRepository.deleteById(id);
    }
}
