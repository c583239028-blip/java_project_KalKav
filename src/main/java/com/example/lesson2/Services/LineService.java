package com.example.lesson2.Services;

import java.time.LocalTime;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.lesson2.Models.StationLine;
import com.example.lesson2.Models.Line;
import com.example.lesson2.Models.Station;
import com.example.lesson2.Models.Travel;
import com.example.lesson2.Repositories.LineRepository;
import com.example.lesson2.Repositories.StationLineRepositories;
import com.example.lesson2.Repositories.TravelRepository;



@Service
public class LineService {
  private final TravelRepository travelRepository; // הוסף את זה

    private final LineRepository lineRepository;
    private final StationLineRepositories stationLineRepositories;

    public LineService(LineRepository lineRepository, StationLineRepositories stationLineRepositories, TravelRepository travelRepository) {
        this.lineRepository = lineRepository;
        this.stationLineRepositories = stationLineRepositories;
        this.travelRepository = travelRepository;
    }

    public List<Line> getAllLine() {
        return lineRepository.findAll();
    }

    public Optional<Line> getLineById(int id) {
        return lineRepository.findById(id);
    }

    public Line addLine(Line line) {
        return lineRepository.save(line);

    }

    public void deleteLine(Line line) {
        lineRepository.delete(line);
    }

    public Optional<Line> findLine1(int num, String origin, String destination) {
        List<Line> lines = lineRepository.findAll().stream()
            .filter(line -> line.getNum() == num && 
                            line.getOrigin().equals(origin) && 
                            line.getDestination().equals(destination))
            .collect(Collectors.toList());
        return lines.isEmpty() ? Optional.empty() : Optional.of(lines.get(0));
    }

    public List<Line> findLine2(int num, String origin) {
        return lineRepository.findAll().stream()
            .filter(line -> line.getNum() == num && 
                            line.getOrigin().equals(origin))
            .collect(Collectors.toList());
    }
public void addStationToLine(int lineId, StationLine stationLine) {
    Optional<Line> lineOptional = lineRepository.findById(lineId);
    if (lineOptional.isPresent()) {
        Line line = lineOptional.get();
        line.getStationsLines().add(stationLine);
        stationLine.setLine(line);
        stationLineRepositories.save(stationLine);
        lineRepository.save(line);
    } else {
        throw new RuntimeException("Line not found");
    }
}
public void removeStationFromLine(int lineId, int stationLineId) {
    Optional<Line> lineOptional = lineRepository.findById(lineId);
    if (lineOptional.isPresent()) {
        Line line = lineOptional.get();
        line.getStationsLines().removeIf(stationLine -> stationLine.getId() == stationLineId);
        lineRepository.save(line);
    } else {
        throw new RuntimeException("Line not found");
    }
}

public List<Travel> findBusesOnLine(int lineNumber) {
    return travelRepository.findAll().stream()
        .filter(travel -> travel.getLine().getNum() == lineNumber)
        .collect(Collectors.toList());
}

public List<Station> getStationsByLine(int lineNumber) {
    List<Line> lines = lineRepository.findByNum(lineNumber);
    if (lines.isEmpty()) {
        return Collections.emptyList();
    }
    return lines.get(0).getStationsLines()
                .stream()
                .map(StationLine::getStation)
                .collect(Collectors.toList());
}

public List<Travel> getSchedule(int lineNumber, int option, LocalTime specificTime) {
    List<Travel> travels = travelRepository.findAll().stream()
        .filter(travel -> travel.getLine().getNum() == lineNumber)
        .collect(Collectors.toList());

    switch (option) {
        case 1: // כל הנסיעות של הקו
            return travels;
        case 2: // הנסיעה הקרובה לשעה
            return travels.stream()
                .filter(travel -> travel.getDepartureTime().isAfter(specificTime))
                .min(Comparator.comparing(Travel::getDepartureTime))
                .map(Collections::singletonList)
                .orElse(Collections.emptyList());
        case 3: // הנסיעה האחרונה ביום
            return travels.stream()
                .max(Comparator.comparing(Travel::getDepartureTime))
                .map(Collections::singletonList)
                .orElse(Collections.emptyList());
        default:
            throw new IllegalArgumentException("Invalid option");
    }
}

}
