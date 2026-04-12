package com.se1020.restaurant.controllers;

import com.se1020.restaurant.models.RestaurantArea;
import com.se1020.restaurant.repositories.AreaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/areas")
@CrossOrigin(origins = "*")
public class AreaController {

    @Autowired
    private AreaRepository areaRepository;

    @GetMapping
    public ResponseEntity<List<RestaurantArea>> getAllAreas() {
        return ResponseEntity.ok(areaRepository.findAll());
    }
}
