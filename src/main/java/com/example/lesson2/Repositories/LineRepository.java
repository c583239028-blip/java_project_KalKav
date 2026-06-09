package com.example.lesson2.Repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.lesson2.Models.Line;

@Repository
public interface LineRepository extends JpaRepository<Line, Integer> {
    Optional<Line> findById(int id);
    
    List<Line> findByNumAndOriginAndDestination(int num, String origin, String destination);
    List<Line> findByNumAndOrigin(int num, String origin);
    List<Line> findByNum(int num);
}
