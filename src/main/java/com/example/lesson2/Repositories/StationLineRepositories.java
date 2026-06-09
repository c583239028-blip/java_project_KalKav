package com.example.lesson2.Repositories;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.lesson2.Models.StationLine;


@Repository
public interface StationLineRepositories extends JpaRepository<StationLine, Integer> {
    Optional<StationLine> findById(int id);

}