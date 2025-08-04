package com.example.demo.controller;

import com.example.demo.entity.SorularAktarim;
import com.example.demo.dto.SorularAktarimDTO;
import com.example.demo.service.SorularAktarimService;
import com.example.demo.mapper.SorularAktarimMapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sorular-aktarim")
public class SorularAktarimController {

    @Autowired
    private SorularAktarimService sorularAktarimService;

    @Autowired
    private SorularAktarimMapper sorularAktarimMapper;

    @GetMapping
    public List<SorularAktarimDTO> getAll() {
        List<SorularAktarim> entities = sorularAktarimService.findAll();
        return entities.stream().map(sorularAktarimMapper::toDto).toList();
    }

    @GetMapping("/{id}")
    public SorularAktarimDTO getById(@PathVariable Integer id) {
        return sorularAktarimService.findById(id)
                .map(sorularAktarimMapper::toDto)
                .orElse(null);
    }

    @PostMapping
    public SorularAktarimDTO create(@RequestBody SorularAktarimDTO dto) {
        SorularAktarim entity = sorularAktarimMapper.toEntity(dto);
        SorularAktarim saved = sorularAktarimService.save(entity);
        return sorularAktarimMapper.toDto(saved);
    }

    @PutMapping("/{id}")
    public SorularAktarimDTO update(@PathVariable Integer id, @RequestBody SorularAktarimDTO dto) {
        SorularAktarim updated = sorularAktarimService.update(id, dto);
        return sorularAktarimMapper.toDto(updated);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        sorularAktarimService.deleteById(id);
    }
}
