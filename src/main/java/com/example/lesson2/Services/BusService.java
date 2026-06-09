package com.example.lesson2.Services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.lesson2.Models.Bus;
import com.example.lesson2.Repositories.BusRepository;

@Service
public class BusService {
    private final BusRepository busRepository;

    public BusService(BusRepository busRepository) {
        this.busRepository = busRepository;
    }

    public List<Bus> getAllBus() {
        return busRepository.findAll();
    }

    public Optional<Bus> getBusById(int id) {
        return busRepository.findById(id);
    }

    public Bus addBus(Bus bus) {
        return busRepository.save(bus);
    }

    public void deleteBus(Bus bus) {
        busRepository.delete(bus);
    }

    public void deleteBus(int busId) {
        busRepository.deleteById(busId);
    }
}
