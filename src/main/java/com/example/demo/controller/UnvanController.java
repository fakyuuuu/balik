package com.example.demo.controller;

import com.example.demo.dto.UnvanDTO;
import com.example.demo.entity.Unvan;
import com.example.demo.mapper.UnvanMapper;
import com.example.demo.service.UnvanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/unvan")
public class UnvanController {

    @Autowired
    private UnvanService unvanService;

    @Autowired
    private UnvanMapper unvanMapper;

    @GetMapping
    public List<UnvanDTO> getAll() {
        List<Unvan> entities = unvanService.findAll();
        return entities.stream()
                .map(unvanMapper::toDto)
                .toList();
    }

    @GetMapping("/{id}")
    public UnvanDTO getById(@PathVariable Integer id) {
        return unvanService.findById(id)
                .map(unvanMapper::toDto)
                .orElse(null);
    }

    @PostMapping
    public UnvanDTO create(@RequestBody UnvanDTO dto) {
        Unvan entity = unvanMapper.toEntity(dto);
        Unvan saved = unvanService.save(entity);
        return unvanMapper.toDto(saved);
    }

    @PutMapping("/{id}")
    public UnvanDTO update(@PathVariable Integer id, @RequestBody UnvanDTO dto) {
        Unvan updated = unvanService.update(id, dto);
        return unvanMapper.toDto(updated);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        unvanService.deleteById(id);
    }
}
