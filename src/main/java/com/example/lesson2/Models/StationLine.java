 package com.example.lesson2.Models;



import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor

@Data
@Entity
public class StationLine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // מספור אוטומטי
    private int id;
    @ManyToOne
     @JsonBackReference(value = "line")
    private Line line;
    @ManyToOne
    @JoinColumn(name = "station_id")
    @JsonBackReference(value = "station")
    private Station station;
    private int Station_number_on_route;

}
