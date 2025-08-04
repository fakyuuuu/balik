package com.example.demo.service;

import com.example.demo.entity.Degerlendirme;
import com.example.demo.repository.DegerlendirmeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.mapper.DegerlendirmeMapper;

import java.util.List;
import java.util.Optional;

@Service
public class DegerlendirmeService {
    @Autowired
    private DegerlendirmeRepository degerlendirmeRepository;

    @Autowired
    private DegerlendirmeMapper degerlendirmeMapper;

    public List<Degerlendirme> findAll() {
        return degerlendirmeRepository.findAll();
    }

    public Optional<Degerlendirme> findById(Integer id) {
        return degerlendirmeRepository.findById(id);
    }

    public Degerlendirme save(Degerlendirme degerlendirme) {
        return degerlendirmeRepository.save(degerlendirme);
    }

    public Degerlendirme update(Integer id, com.example.demo.dto.DegerlendirmeDTO dto) {
        Degerlendirme entity = degerlendirmeRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Degerlendirme not found"));
        entity.setDegNo(id);
        degerlendirmeMapper.updateEntityFromDto(dto, entity);
        return degerlendirmeRepository.save(entity);
    }

    public void deleteById(Integer id) {
        degerlendirmeRepository.deleteById(id);
    }
}
