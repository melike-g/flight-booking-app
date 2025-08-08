package com.example.flight.flight_booking_app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/yolcu")
public class YolcuController {

    @Autowired
    private YolcuRepository yolcuRepository;

    // CREATE - Yolcu oluşturma
    @PostMapping
    public Yolcu createYolcu(@RequestBody Yolcu yolcu) {
        return yolcuRepository.save(yolcu);
    }

    // READ - Tüm yolcuları listeleme
    @GetMapping
    public List<Yolcu> getAllYolcular() {
        return yolcuRepository.findAll();
    }

    // READ - Belirli bir yolcuyu getirme
    @GetMapping("/{id}")
    public ResponseEntity<Yolcu> getYolcuById(@PathVariable Long id) {
        Optional<Yolcu> yolcu = yolcuRepository.findById(id);
        return yolcu.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // UPDATE - Yolcuyu güncelleme
    @PutMapping("/{id}")
    public ResponseEntity<Yolcu> updateYolcu(@PathVariable Long id, @RequestBody Yolcu yolcuDetaylari) {
        Optional<Yolcu> yolcuOptional = yolcuRepository.findById(id);
        if (yolcuOptional.isPresent()) {
            Yolcu yolcu = yolcuOptional.get();
            yolcu.setAd(yolcuDetaylari.getAd());
            yolcu.setSoyad(yolcuDetaylari.getSoyad());
            Yolcu updatedYolcu = yolcuRepository.save(yolcu);
            return ResponseEntity.ok(updatedYolcu);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE - Yolcuyu silme
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteYolcu(@PathVariable Long id) {
        if (yolcuRepository.existsById(id)) {
            yolcuRepository.deleteById(id);
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}