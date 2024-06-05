package com.example.sportservice.controller;

import com.example.sportservice.model.Sport;
import com.example.sportservice.repository.SportRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sports")
public class SportController {

    @Autowired
    private SportRepository sportRepository;

    @PostMapping("/")
    public Sport addSport(@RequestBody Sport sport) {
        return sportRepository.save(sport);
    }

    @GetMapping("/")
    public List<Sport> getAllSports() {
        return sportRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Sport> getSportById(@PathVariable int id) {
        return sportRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Sport> updateSport(@PathVariable int id, @RequestBody Sport sportDetails) {
        return sportRepository.findById(id)
                .map(sport -> {
                    sport.setName(sportDetails.getName());
                    return ResponseEntity.ok(sportRepository.save(sport));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteSport(@PathVariable int id) {
        return sportRepository.findById(id)
                .map(sport -> {
                    sportRepository.delete(sport);
                    return ResponseEntity.ok().build();
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/byName/{name}")
    public ResponseEntity<List<Sport>> getSiteByName(@PathVariable("name") String name) {
        List<Sport> events = sportRepository.findByName(name);
        return new ResponseEntity<>(events, HttpStatus.OK);
    }
}