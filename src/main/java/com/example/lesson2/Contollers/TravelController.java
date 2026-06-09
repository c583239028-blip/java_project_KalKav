package com.example.lesson2.Contollers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.lesson2.Models.Bus;
import com.example.lesson2.Models.Line;
import com.example.lesson2.Models.Travel;
import com.example.lesson2.Services.TravelService;

import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/travels")
public class TravelController {

    @Autowired
    private TravelService travelService;

    @GetMapping
    public ResponseEntity<List<Travel>> getAllTravels() {
        List<Travel> travels = travelService.getAllTravel();
        return ResponseEntity.ok(travels); // מחזירים את כל הנסיעות
    }

    @GetMapping("/{id}")
    public ResponseEntity<Travel> getTravelById(@PathVariable int id) {
        Optional<Travel> travel = travelService.getTravelById(id);
        return travel.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build()); // מחזירים 404 אם לא נמצא
    }

    @PostMapping
    public ResponseEntity<Travel> addTravel(@RequestBody Travel travel) {
        Travel createdTravel = travelService.addTravel(travel);
        return ResponseEntity.status(201).body(createdTravel); // מחזירים 201 עם הנסיעה שנוצרה
    }

    @PostMapping("/create")
    public ResponseEntity<Travel> createTravel(@RequestBody TravelRequest request) {
        Travel travel = travelService.createTravel(request.getBus(), request.getLine(), request.getDepartureTime());
        return ResponseEntity.status(201).body(travel); // מחזירים 201 עם הנסיעה שנוצרה
    }

    @GetMapping("/arrival-time")
    public ResponseEntity<LocalTime> findArrivalTimeByStation(@RequestParam int stationNumber,
            @RequestParam int lineNumber) {
        Optional<LocalTime> arrivalTime = travelService.findArrivalTimeByStation(stationNumber, lineNumber);
        return arrivalTime.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build()); // מחזירים 404 אם לא נמצא
    }

    // מחלקה פנימית עבור בקשה ליצירת נסיעה
    public static class TravelRequest {
        private Bus bus;
        private Line line;
        private LocalTime departureTime;

        // getters and setters
        public Bus getBus() {
            return bus;
        }

        public void setBus(Bus bus) {
            this.bus = bus;
        }

        public Line getLine() {
            return line;
        }

        public void setLine(Line line) {
            this.line = line;
        }

        public LocalTime getDepartureTime() {
            return departureTime;
        }

        public void setDepartureTime(LocalTime departureTime) {
            this.departureTime = departureTime;
        }
    }
}
