package com.example.demo.service;

import com.example.demo.entity.UniteSonucOnay;
import com.example.demo.repository.UniteSonucOnayRepository;
import com.example.demo.dto.UniteSonucOnayDTO;
import com.example.demo.mapper.UniteSonucOnayMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UniteSonucOnayService {

    @Autowired
    private UniteSonucOnayRepository repository;

    @Autowired
    private UniteSonucOnayMapper mapper;

    public List<UniteSonucOnay> findAll() {
        return repository.findAll();
    }

    public Optional<UniteSonucOnay> findById(Integer id) {
        return repository.findById(id);
    }

    public UniteSonucOnay save(UniteSonucOnay entity) {
        return repository.save(entity);
    }

    public UniteSonucOnay update(Integer id, UniteSonucOnayDTO dto) {
        UniteSonucOnay entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Kayıt bulunamadı"));
        entity.setSonucOnayId(id);
        mapper.updateEntityFromDto(dto, entity);
        return repository.save(entity);
    }

    public void deleteById(Integer id) {
        repository.deleteById(id);
    }
}
