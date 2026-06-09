package com.example.lesson2.Models;

import java.time.LocalTime;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor

@Data
@Entity
public class Travel {
        @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // מספור אוטומטי
    private int id;
    @ManyToOne
    @JsonManagedReference(value = "busTravel")
    private Bus bus;
    // @ManyToOne
    // @JsonManagedReference(value = "driverTravel")
    // private MyDriver driver_id;
    @ManyToOne
    @JsonManagedReference(value = "lineTravel")
    private Line line;
    private LocalTime departureTime;

}
