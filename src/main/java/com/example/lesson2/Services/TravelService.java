package com.example.lesson2.Services;

import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.lesson2.Repositories.TravelRepository;
import com.example.lesson2.Models.Bus;
import com.example.lesson2.Models.Line;
import com.example.lesson2.Models.Travel;

@Service
public class TravelService{
         
private final TravelRepository travelRepository;

    public TravelService(TravelRepository travelRepository) {
        this.travelRepository = travelRepository;
    }

    public List<Travel> getAllTravel() {
        return travelRepository.findAll();
    }

    public Optional<Travel> getTravelById(int id) {
        return travelRepository.findById(id);
    }

    public Travel addTravel(Travel travel) {
        return travelRepository.save(travel);
    }
public Travel createTravel(Bus bus, Line line, LocalTime departureTime) {
    Travel travel = new Travel();
    travel.setBus(bus);
    travel.setLine(line);
    travel.setDepartureTime(departureTime);
    return travelRepository.save(travel);
}
public Optional<LocalTime> findArrivalTimeByStation(int stationNumber, int lineNumber) {
    List<Travel> travels = travelRepository.findAll(); // הנחה שיש לך TravelRepository
    for (Travel travel : travels) {
        if (travel.getLine().getNum() == lineNumber) {
            // חישוב זמן הגעה על פי מספר התחנה
            // הנחה: זמן נסיעה בין תחנות הוא דקה
            int travelTime = travel.getLine().getStationsLines().stream()
                .filter(stationLine -> stationLine.getStation_number_on_route() <= stationNumber)
                .mapToInt(stationLine -> 1) // כל תחנה היא דקה
                .sum();
            return Optional.of(travel.getDepartureTime().plusMinutes(travelTime));
        }
    }
    return Optional.empty(); // אם לא נמצא
}

}
