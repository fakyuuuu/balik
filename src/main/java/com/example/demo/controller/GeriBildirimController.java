package com.example.demo.controller;

import com.example.demo.entity.GeriBildirim;
import com.example.demo.service.GeriBildirimService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/geribildirim")
public class GeriBildirimController {
    @Autowired
    private GeriBildirimService geriBildirimService;

    @Autowired
    private com.example.demo.mapper.GeriBildirimMapper geriBildirimMapper;

    @GetMapping
    public List<com.example.demo.dto.GeriBildirimDTO> getAll() {
        List<GeriBildirim> entities = geriBildirimService.findAll();
        return entities.stream().map(geriBildirimMapper::toDto).toList();
    }

    @GetMapping("/{id}")
    public com.example.demo.dto.GeriBildirimDTO getById(@PathVariable Integer id) {
        return geriBildirimService.findById(id)
                .map(geriBildirimMapper::toDto)
                .orElse(null);
    }

    @PostMapping
    public com.example.demo.dto.GeriBildirimDTO create(@RequestBody com.example.demo.dto.GeriBildirimDTO dto) {
        GeriBildirim entity = geriBildirimMapper.toEntity(dto);
        GeriBildirim saved = geriBildirimService.save(entity);
        return geriBildirimMapper.toDto(saved);
    }

    @PutMapping("/{id}")
    public com.example.demo.dto.GeriBildirimDTO update(@PathVariable Integer id, @RequestBody com.example.demo.dto.GeriBildirimDTO dto) {
        GeriBildirim updated = geriBildirimService.update(id, dto);
        return geriBildirimMapper.toDto(updated);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        geriBildirimService.deleteById(id);
    }
}
