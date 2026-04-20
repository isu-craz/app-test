package com.se1020.restaurant.controllers;

import com.se1020.restaurant.models.Waiter;
import com.se1020.restaurant.repositories.WaiterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/waiters")
@CrossOrigin(origins = "*")
public class WaiterController {

    @Autowired
    private WaiterRepository waiterRepository;

    @GetMapping
    public List<Waiter> getAllWaiters() {
        return waiterRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<Waiter> createWaiter(@RequestBody Waiter waiter) {
        if (waiter.getId() != null) {
            java.util.Optional<Waiter> existingWaiterOpt = waiterRepository.findById(waiter.getId());
            if (existingWaiterOpt.isPresent()) {
                Waiter existingWaiter = existingWaiterOpt.get();
                existingWaiter.setUsername(waiter.getUsername());
                existingWaiter.setEmail(waiter.getEmail());
                if (waiter.getPassword() != null && !waiter.getPassword().isEmpty()) {
                    existingWaiter.setPassword(waiter.getPassword());
                }
                return ResponseEntity.ok(waiterRepository.save(existingWaiter));
            }
        }
        if (waiter.getEmployeeId() == null || waiter.getEmployeeId().isEmpty()) {
            // Auto generate ID if not provided
            waiter.setEmployeeId("W-" + (100 + waiterRepository.count()));
        }
        return ResponseEntity.ok(waiterRepository.save(waiter));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteWaiter(@PathVariable Integer id) {
        return waiterRepository.findById(id).map(w -> {
            waiterRepository.delete(w);
            return ResponseEntity.ok().build();
        }).orElse(ResponseEntity.notFound().build());
    }
}
