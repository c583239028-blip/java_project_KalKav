package com.example.lesson2.Services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.lesson2.Models.MyDriver;
import com.example.lesson2.Repositories.DriverRepository;

import jakarta.transaction.Transactional;

@Service
public class DriverService {

    private final DriverRepository driverRepository;

    public DriverService(DriverRepository driverRepository) {
        this.driverRepository = driverRepository;
    }

    public List<MyDriver> getAllDriver() {
        return driverRepository.findAll();
    }

    public Optional<MyDriver> getDriverById(int id) {
        return driverRepository.findById(id);
    }

    public MyDriver addDriver(MyDriver driver) {
        return driverRepository.save(driver);
    }

    public void deleteDriver(int id) {
        driverRepository.deleteById(id);
    }

    @Transactional
    public void updateDriverRating(int driverId, int newRating) {
        MyDriver driver = driverRepository.findById(driverId)
            .orElseThrow(() -> new RuntimeException("Driver not found"));
        driver.setRating(newRating);
        driverRepository.save(driver); 
    }
}
