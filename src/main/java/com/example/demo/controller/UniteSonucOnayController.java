package com.example.demo.controller;

import com.example.demo.dto.UniteSonucOnayDTO;
import com.example.demo.entity.UniteSonucOnay;
import com.example.demo.mapper.UniteSonucOnayMapper;
import com.example.demo.service.UniteSonucOnayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/unite-sonuc-onay")
public class UniteSonucOnayController {

    @Autowired
    private UniteSonucOnayService service;

    @Autowired
    private UniteSonucOnayMapper mapper;

    @GetMapping
    public List<UniteSonucOnayDTO> getAll() {
        return service.findAll().stream().map(mapper::toDto).toList();
    }

    @GetMapping("/{id}")
    public UniteSonucOnayDTO getById(@PathVariable Integer id) {
        return service.findById(id).map(mapper::toDto).orElse(null);
    }

    @PostMapping
    public UniteSonucOnayDTO create(@RequestBody UniteSonucOnayDTO dto) {
        UniteSonucOnay entity = mapper.toEntity(dto);
        return mapper.toDto(service.save(entity));
    }

    @PutMapping("/{id}")
    public UniteSonucOnayDTO update(@PathVariable Integer id, @RequestBody UniteSonucOnayDTO dto) {
        return mapper.toDto(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        service.deleteById(id);
    }
}