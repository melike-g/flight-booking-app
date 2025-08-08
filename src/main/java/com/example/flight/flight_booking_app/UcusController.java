package com.example.flight.flight_booking_app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/ucus")
public class UcusController {

    @Autowired
    private UcusRepository ucusRepository;

    @Autowired
    private YolcuRepository yolcuRepository;

    // CREATE - Uçuş oluşturma
    @PostMapping
    public Ucus createUcus(@RequestBody Ucus ucus) {
        return ucusRepository.save(ucus);
    }

    // READ - Tüm uçuşları listeleme
    @GetMapping
    public List<Ucus> getAllUcuslar() {
        return ucusRepository.findAll();
    }

    // READ - Belirli bir uçuşu getirme
    @GetMapping("/{id}")
    public ResponseEntity<Ucus> getUcusById(@PathVariable Long id) {
        Optional<Ucus> ucus = ucusRepository.findById(id);
        return ucus.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // UPDATE - Uçuşu güncelleme
    @PutMapping("/{id}")
    public ResponseEntity<Ucus> updateUcus(@PathVariable Long id, @RequestBody Ucus ucusDetaylari) {
        Optional<Ucus> ucusOptional = ucusRepository.findById(id);
        if (ucusOptional.isPresent()) {
            Ucus ucus = ucusOptional.get();
            ucus.setKalkisNoktasi(ucusDetaylari.getKalkisNoktasi());
            ucus.setVarisNoktasi(ucusDetaylari.getVarisNoktasi());
            Ucus updatedUcus = ucusRepository.save(ucus);
            return ResponseEntity.ok(updatedUcus);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE - Uçuşu silme
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUcus(@PathVariable Long id) {
        if (ucusRepository.existsById(id)) {
            ucusRepository.deleteById(id);
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // YOLCU EKLEME - Uçuşa yolcu ekleme endpoint'i
    @PostMapping("/{ucusId}/yolcu/{yolcuId}")
    public ResponseEntity<Ucus> addYolcuToUcus(@PathVariable Long ucusId, @PathVariable Long yolcuId) {
        Optional<Ucus> ucusOptional = ucusRepository.findById(ucusId);
        Optional<Yolcu> yolcuOptional = yolcuRepository.findById(yolcuId);

        if (ucusOptional.isPresent() && yolcuOptional.isPresent()) {
            Ucus ucus = ucusOptional.get();
            Yolcu yolcu = yolcuOptional.get();
            ucus.addYolcu(yolcu); // İlişkiyi kurma
            Ucus updatedUcus = ucusRepository.save(ucus);
            return ResponseEntity.ok(updatedUcus);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}