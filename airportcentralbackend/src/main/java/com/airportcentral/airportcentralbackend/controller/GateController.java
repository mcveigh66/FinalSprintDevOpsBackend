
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

import com.airportcentral.airportcentralbackend.entity.Gate;
import com.airportcentral.airportcentralbackend.repository.GateRepository;

@RestController
@RequestMapping("/api/gates")
@CrossOrigin(origins = "*")
public class GateController {

    private final GateRepository gateRepository;

    public GateController(GateRepository gateRepository) {
        this.gateRepository = gateRepository;
    }

    @GetMapping
    public List<Gate> getAllGates() {
        return gateRepository.findAll();
    }

    @GetMapping("/{id}")
    public Gate getGateById(@PathVariable Long id) {
        return gateRepository.findById(id).orElseThrow();
    }

    @PostMapping
    public Gate createGate(@RequestBody Gate gate) {
        return gateRepository.save(gate);
    }

    @PutMapping("/{id}")
    public Gate updateGate(@PathVariable Long id,
                           @RequestBody Gate updatedGate) {
        Gate gate = gateRepository.findById(id).orElseThrow();

        gate.setGateNumber(updatedGate.getGateNumber());
        gate.setTerminal(updatedGate.getTerminal());
        gate.setStatus(updatedGate.getStatus());
        gate.setAirport(updatedGate.getAirport());

        return gateRepository.save(gate);
    }

    @DeleteMapping("/{id}")
    public void deleteGate(@PathVariable Long id) {
        gateRepository.deleteById(id);
    }
}

