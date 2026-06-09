package com.example.lesson2.Models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor

@Data
@Entity
public class Line {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // מספור אוטומטי
    private int id;
    private int num;
    private String origin;
    private String destination;
    @OneToMany(mappedBy = "line",cascade = CascadeType.ALL)
    @JsonBackReference(value = "stationLine")
    private List<StationLine> stationsLines;

    @OneToMany(mappedBy = "line",cascade = CascadeType.ALL)
    @JsonBackReference(value = "travelLine")
    private List<Travel> travel;

}

