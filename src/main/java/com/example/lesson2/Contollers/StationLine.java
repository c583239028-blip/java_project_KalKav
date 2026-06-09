package com.example.lesson2.Contollers;

import com.example.lesson2.Services.StationOnRouteLineService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.lesson2.Models.Station;

@RestController
@RequestMapping("/stationLine")
public class StationLine {

}

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;

// import java.util.List;
// import java.util.Optional;

// @RestController
// @RequestMapping("/api/station-lines")
// public class StationLineController {

// @Autowired
// private StationOnRouteLineService stationOnRouteLineService;

// @GetMapping
// public ResponseEntity<List<StationLine>> getAllStationLines() {
// List<StationLine> stationLines = stationOnRouteLineService.getAllStation();
// return ResponseEntity.ok(stationLines); // מחזירים את כל התחנות בקווים
// }

// @GetMapping("/{id}")
// public ResponseEntity<StationLine> getStationLineById(@PathVariable int id) {
// Optional<StationLine> stationLine =
// stationOnRouteLineService.geStationById(id);
// return stationLine.map(ResponseEntity::ok)
// .orElse(ResponseEntity.notFound().build()); // מחזירים 404 אם לא נמצא
// }

// @PostMapping
// public ResponseEntity<StationLine> addStationLine(@RequestBody StationLine
// stationLine) {
// StationLine createdStationLine =
// stationOnRouteLineService.addStationLine(stationLine);
// return ResponseEntity.status(201).body(createdStationLine); // מחזירים 201 עם
// התחנה שנוספה
// }
// }
