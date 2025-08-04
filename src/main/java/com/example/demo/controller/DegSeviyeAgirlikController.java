package com.example.demo.controller;

import com.example.demo.entity.DegSeviyeAgirlik;
import com.example.demo.service.DegSeviyeAgirlikService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pys-deg-seviye-agirlik")
public class DegSeviyeAgirlikController {

    @Autowired
    private DegSeviyeAgirlikService service;

    // Tüm verileri getir
    @GetMapping
    public ResponseEntity<List<DegSeviyeAgirlik>> getAll() {
        List<DegSeviyeAgirlik> entities = service.findAllEntities();
        if (entities.isEmpty()) {
            return ResponseEntity.noContent().build(); // İçerik yoksa 204 döner
        }
        return ResponseEntity.ok(entities); // Başarılıysa 200 döner
    }

    // ID'ye göre veri getir
    @GetMapping("/{id}")
    public ResponseEntity<DegSeviyeAgirlik> getById(@PathVariable Long id) {
        DegSeviyeAgirlik entity = service.findById(id);
        if (entity == null) {
            return ResponseEntity.notFound().build(); // Veri bulunamazsa 404 döner
        }
        return ResponseEntity.ok(entity); // Başarılıysa 200 döner
    }

    // Yeni veri oluştur
    @PostMapping
    public ResponseEntity<DegSeviyeAgirlik> create(@RequestBody DegSeviyeAgirlik entity) {
        DegSeviyeAgirlik savedEntity = service.saveEntity(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEntity); // Başarılıysa 201 döner
    }

    // Veriyi güncelle
    @PutMapping("/{id}")
    public ResponseEntity<DegSeviyeAgirlik> update(@PathVariable Long id, @RequestBody DegSeviyeAgirlik entity) {
        DegSeviyeAgirlik updatedEntity = service.updateEntity(id, entity);
        if (updatedEntity == null) {
            return ResponseEntity.notFound().build(); // Veri bulunamazsa 404 döner
        }
        return ResponseEntity.ok(updatedEntity); // Başarılıysa 200 döner
    }

    // Veriyi sil
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build(); // Başarılıysa 204 döner
    }
}
