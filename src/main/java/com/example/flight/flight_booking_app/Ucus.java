package com.example.flight.flight_booking_app;

import lombok.Data;
import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Data
public class Ucus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String kalkisNoktasi;
    private String varisNoktasi;
    private String ucusNumarasi;

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
            name = "ucus_yolcu",
            joinColumns = @JoinColumn(name = "ucus_id"),
            inverseJoinColumns = @JoinColumn(name = "yolcu_id")
    )
    private Set<Yolcu> yolcular = new HashSet<>();

    public void addYolcu(Yolcu yolcu) {
        this.yolcular.add(yolcu);
        yolcu.getUcuslar().add(this);
    }

    public void removeYolcu(Yolcu yolcu) {
        this.yolcular.remove(yolcu);
        yolcu.getUcuslar().remove(this);
    }
}