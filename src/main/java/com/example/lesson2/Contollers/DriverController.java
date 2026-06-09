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

import com.example.lesson2.Models.MyDriver;
import com.example.lesson2.Services.DriverService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
@RequestMapping("/driver")
public class DriverController {
    private final DriverService driverService;
     public DriverController(DriverService driverService){
        this.driverService=driverService;
     }
    @GetMapping("/all")
    public ResponseEntity<List<MyDriver>> getAll() {
        return ResponseEntity.ok().body(driverService.getAllDriver());
    }

    // הוספת נהג חדש
    @PostMapping("/addDrivers")
    public ResponseEntity<MyDriver> add(@RequestBody MyDriver driver) {
        return ResponseEntity.status(HttpStatus.CREATED).body(driverService.addDriver(driver));
    }
    
    // מציאת נהג לפי id
    @GetMapping("/byid/{id}")
    public ResponseEntity<MyDriver> getById(@PathVariable int id) {
        Optional<MyDriver> myDriver = driverService.getDriverById(id);
        if (myDriver.isPresent())
            return ResponseEntity.ok().body(myDriver.get());
        return ResponseEntity.notFound().build();
    }
// מחיקת נהג
    @DeleteMapping("/delet")
    public ResponseEntity<String>  deletDrive(@RequestBody int id) {    
        Optional<MyDriver> driver = driverService.getDriverById(id);
        if (driver.isPresent()){
         driverService.deleteDriver(id);
            return ResponseEntity.ok().body("נמחק בהצלחה");}
        return ResponseEntity.notFound().build();
    }
}
