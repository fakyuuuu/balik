package com.example.demo.controller;

import com.example.demo.entity.Degerlendirme;
import com.example.demo.service.DegerlendirmeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/degerlendirme")
public class DegerlendirmeController {
    @Autowired
    private DegerlendirmeService degerlendirmeService;

    @Autowired
    private com.example.demo.mapper.DegerlendirmeMapper degerlendirmeMapper;

    @GetMapping
    public List<com.example.demo.dto.DegerlendirmeDTO> getAll() {
        List<Degerlendirme> entities = degerlendirmeService.findAll();
        return entities.stream().map(degerlendirmeMapper::toDto).toList();
    }

    @GetMapping("/{id}")
    public com.example.demo.dto.DegerlendirmeDTO getById(@PathVariable Integer id) {
        return degerlendirmeService.findById(id)
                .map(degerlendirmeMapper::toDto)
                .orElse(null);
    }

    @PostMapping
    public com.example.demo.dto.DegerlendirmeDTO create(@RequestBody com.example.demo.dto.DegerlendirmeDTO dto) {
        Degerlendirme entity = degerlendirmeMapper.toEntity(dto);
        Degerlendirme saved = degerlendirmeService.save(entity);
        return degerlendirmeMapper.toDto(saved);
    }

    @PutMapping("/{id}")
    public com.example.demo.dto.DegerlendirmeDTO update(@PathVariable Integer id, @RequestBody com.example.demo.dto.DegerlendirmeDTO dto) {
        Degerlendirme updated = degerlendirmeService.update(id, dto);
        return degerlendirmeMapper.toDto(updated);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        degerlendirmeService.deleteById(id);
    }
}
