package com.example.lesson2.Contollers;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.lesson2.Models.Station;
import com.example.lesson2.Services.StationService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
@RequestMapping("/station")
public class StationController {
      private final StationService stationService;
public StationController(StationService stationService) {
        this.stationService = stationService;
    }
 @PostMapping("/addstation")
    public ResponseEntity<Station> add(@RequestBody Station station) {
        return ResponseEntity.status(HttpStatus.CREATED).body(stationService.addStation(station));
    } 
    @GetMapping("/all")
    public ResponseEntity<List<Station>> getAll() {
        return ResponseEntity.ok().body(stationService.getAllStation());
}
  @GetMapping("/byid/{id}")
    public ResponseEntity<Station> getById(@PathVariable int id) {
        Optional<Station> station = stationService.getStationById(id);
        if (station.isPresent())
            return ResponseEntity.ok().body(station.get());
        return ResponseEntity.notFound().build();
    }

    // מוחק אוטובוס מהמערכת
    @DeleteMapping("/delet")
    public ResponseEntity<String>deletBu(@RequestBody int id) {    
        Optional<Station> bus = stationService.getStationById(id);
        if (bus.isPresent()){
         stationService.deleteStationById(id);
            return ResponseEntity.ok().body("נמחק בהצלחה");}
        return ResponseEntity.notFound().build();
    }
}



