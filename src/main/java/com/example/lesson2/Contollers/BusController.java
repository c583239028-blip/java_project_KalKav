package com.example.lesson2.Contollers;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.lesson2.Models.Bus;
import com.example.lesson2.Services.BusService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
@RequestMapping("/bus")
public class BusController {
private final BusService busService;
     public BusController(BusService busService){
        this.busService=busService;
     }

 @GetMapping("/all")
    public ResponseEntity<List<Bus>> getAll() {
        return ResponseEntity.ok().body(busService.getAllBus());
}
  @GetMapping("/byid/{id}")
    public ResponseEntity<Bus> getById(@PathVariable int id) {
        Optional<Bus> bus = busService.getBusById(id);
        if (bus.isPresent())
            return ResponseEntity.ok().body(bus.get());
        return ResponseEntity.notFound().build();
    }
    // מוסיף אוטובוס חדש
    @PostMapping("/add")
    public Bus add(@RequestBody Bus bus) {
        return busService.addBus(bus);
    }
    // מוחק אוטובוס מהמערכת
    @DeleteMapping("/delet")
    public ResponseEntity<String>deletBu(@RequestBody int id) {    
        Optional<Bus> bus = busService.getBusById(id);
        if (bus.isPresent()){
         busService.deleteBus(id);
            return ResponseEntity.ok().body("נמחק בהצלחה");}
        return ResponseEntity.notFound().build();
    }
}

