package com.example.demo.service;

import com.example.demo.entity.DegSeviyeAgirlik;
import com.example.demo.repository.DegSeviyeAgirlikRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DegSeviyeAgirlikService {

    @Autowired
    private DegSeviyeAgirlikRepository repository;

    // Tüm verileri getir
    public List<DegSeviyeAgirlik> findAllEntities() {
        return repository.findAll();
    }

    // ID'ye göre veri getir
    public DegSeviyeAgirlik findById(Long id) {
        Optional<DegSeviyeAgirlik> result = repository.findById(id);
        return result.orElse(null); // Eğer bulunmazsa null döner
    }

    // Yeni veri oluştur
    public DegSeviyeAgirlik saveEntity(DegSeviyeAgirlik entity) {
        return repository.save(entity);
    }

    // Veriyi güncelle
    public DegSeviyeAgirlik updateEntity(Long id, DegSeviyeAgirlik entity) {
        if (repository.existsById(id)) {
            entity.setDegSeviyeNo(id); // Güncellenmek istenen verinin id'sini ayarla
            return repository.save(entity);
        } else {
            return null; // Veri bulunamazsa null döner
        }
    }

    // Veriyi sil
    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
