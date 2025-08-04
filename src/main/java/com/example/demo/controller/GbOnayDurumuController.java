package com.example.demo.controller;

import com.example.demo.entity.GbOnayDurumu;
import com.example.demo.service.GbOnayDurumuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/gbonaydurumu")
public class GbOnayDurumuController {
    @Autowired
    private GbOnayDurumuService gbOnayDurumuService;

    @Autowired
    private com.example.demo.mapper.GbOnayDurumuMapper gbOnayDurumuMapper;

    @GetMapping
    public List<com.example.demo.dto.GbOnayDurumuDTO> getAll() {
        List<GbOnayDurumu> entities = gbOnayDurumuService.findAll();
        return entities.stream().map(gbOnayDurumuMapper::toDto).toList();
    }

    @GetMapping("/{id}")
    public com.example.demo.dto.GbOnayDurumuDTO getById(@PathVariable Integer id) {
        return gbOnayDurumuService.findById(id)
                .map(gbOnayDurumuMapper::toDto)
                .orElse(null);
    }

    @PostMapping
    public com.example.demo.dto.GbOnayDurumuDTO create(@RequestBody com.example.demo.dto.GbOnayDurumuDTO dto) {
        GbOnayDurumu entity = gbOnayDurumuMapper.toEntity(dto);
        GbOnayDurumu saved = gbOnayDurumuService.save(entity);
        return gbOnayDurumuMapper.toDto(saved);
    }

    @PutMapping("/{id}")
    public com.example.demo.dto.GbOnayDurumuDTO update(@PathVariable Integer id, @RequestBody com.example.demo.dto.GbOnayDurumuDTO dto) {
        GbOnayDurumu updated = gbOnayDurumuService.update(id, dto);
        return gbOnayDurumuMapper.toDto(updated);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        gbOnayDurumuService.deleteById(id);
    }
}
