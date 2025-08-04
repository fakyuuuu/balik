package com.example.demo.controller;

import com.example.demo.dto.ParametrelerDTO;
import com.example.demo.entity.Parametreler;
import com.example.demo.mapper.ParametrelerMapper;
import com.example.demo.service.ParametrelerService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/parametreler")
public class ParametrelerController {

    @Autowired
    private ParametrelerService parametrelerService;

    @Autowired
    private ParametrelerMapper parametrelerMapper;

    // Tümünü getir
    @GetMapping
    public ResponseEntity<List<ParametrelerDTO>> getAll() {
        List<Parametreler> list = parametrelerService.findAll();
        List<ParametrelerDTO> dtoList = list.stream()
                .map(parametrelerMapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtoList);
    }

    // ID ile getir
    @GetMapping("/{id}")
    public ResponseEntity<ParametrelerDTO> getById(@PathVariable Long id) {
        Optional<Parametreler> optional = parametrelerService.findById(id);
        return optional.map(entity -> ResponseEntity.ok(parametrelerMapper.toDto(entity)))
                .orElse(ResponseEntity.notFound().build());
    }

    // Kaydet
    @PostMapping
    public ResponseEntity<ParametrelerDTO> save(@RequestBody ParametrelerDTO dto) {
        Parametreler entity = parametrelerMapper.toEntity(dto);
        Parametreler saved = parametrelerService.save(entity);
        return ResponseEntity.ok(parametrelerMapper.toDto(saved));
    }

    // Güncelle
    @PutMapping("/{id}")
    public ResponseEntity<ParametrelerDTO> update(@PathVariable Long id, @RequestBody ParametrelerDTO dto) {
        Parametreler updated = parametrelerService.update(id, dto);
        return ResponseEntity.ok(parametrelerMapper.toDto(updated));
    }

    // Sil
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        parametrelerService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
