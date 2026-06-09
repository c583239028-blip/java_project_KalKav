package com.example.lesson2.Repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.lesson2.Models.Station;



@Repository
public interface StationRepository extends JpaRepository<Station, Integer> {
    Optional<Station> findById(int id);
        Optional<Station>  findByName(String name);
}
