package com.example.lesson2.Repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.lesson2.Models.Travel;



@Repository
public interface TravelRepository extends JpaRepository<Travel, Integer> {
Optional<Travel>  findById(int id);
}
