
package com.example.lesson2.Services;



import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.lesson2.Models.Line;
import com.example.lesson2.Models.Station;
import com.example.lesson2.Models.StationLine;
import com.example.lesson2.Repositories.StationLineRepositories;
import com.example.lesson2.Repositories.StationLineRepositories;
@Service
public class StationOnRouteLineService {
 private final StationLineRepositories stationOnRouteLineRepositories;

    public StationOnRouteLineService( StationLineRepositories stationOnRouteLineRepositories) {
        this.stationOnRouteLineRepositories = stationOnRouteLineRepositories;
    }

    public List<StationLine> getAllStation() {
        return stationOnRouteLineRepositories.findAll();
    }

    public Optional<StationLine> geStationById(int id) {
        return stationOnRouteLineRepositories.findById(id);
    }

    public StationLine addStationLine(StationLine prod) {
        return stationOnRouteLineRepositories.save(prod);
    }

}
