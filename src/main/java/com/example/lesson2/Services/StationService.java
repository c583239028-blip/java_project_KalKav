
package com.example.lesson2.Services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.lesson2.Models.Station;
import com.example.lesson2.Repositories.StationRepository;

@Service
public class StationService {
    private final StationRepository stationRepository;

    public StationService(StationRepository stationRepository) {
        this.stationRepository = stationRepository;
    }

    public List<Station> getAllStation() {
        return stationRepository.findAll();
    }

    public Optional<Station> getStationById(int id) {
        return stationRepository.findById(id);
    }
  

    public Station addStation(Station prod) {
        return stationRepository.save(prod);
    }
    public void deletStation(Station prod){
         stationRepository.delete(prod);
    }
    public void deleteStationById(int id) {
    stationRepository.deleteById(id);
}
// public list<Line> findLine(int id){
//    Optional <Station>s= getStationById(id);
// if (s!=null) {
//     list<Line>=s.get
// }
// }
}
