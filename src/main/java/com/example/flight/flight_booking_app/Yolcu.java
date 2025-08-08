package com.example.flight.flight_booking_app;

import com.example.flight.flight_booking_app.Ucus;
import lombok.Data;
import jakarta.persistence.*; // Burası değişti!
import java.util.HashSet;
import java.util.Set;

@Entity
@Data
public class Yolcu {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String ad;
    private String soyad;

    @ManyToMany(mappedBy = "yolcular")
    private Set<Ucus> ucuslar = new HashSet<>();

}