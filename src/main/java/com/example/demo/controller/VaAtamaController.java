package com.example.demo.controller;

import com.example.demo.dto.VaAtamaDTO;
import com.example.demo.entity.VaAtama;
import com.example.demo.mapper.VaAtamaMapper;
import com.example.demo.service.VaAtamaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vaatama")
public class VaAtamaController {

    @Autowired
    private VaAtamaService vaAtamaService;

    @Autowired
    private VaAtamaMapper vaAtamaMapper;

    @GetMapping
    public List<VaAtamaDTO> getAll() {
        List<VaAtama> entities = vaAtamaService.findAll();
        return entities.stream()
                .map(vaAtamaMapper::toDto)
                .toList();
    }

    @GetMapping("/{id}")
    public VaAtamaDTO getById(@PathVariable Integer id) {
        return vaAtamaService.findById(id)
                .map(vaAtamaMapper::toDto)
                .orElse(null);
    }

    @PostMapping
    public VaAtamaDTO create(@RequestBody VaAtamaDTO dto) {
        VaAtama entity = vaAtamaMapper.toEntity(dto);
        VaAtama saved = vaAtamaService.save(entity);
        return vaAtamaMapper.toDto(saved);
    }

    @PutMapping("/{id}")
    public VaAtamaDTO update(@PathVariable Integer id, @RequestBody VaAtamaDTO dto) {
        VaAtama updated = vaAtamaService.update(id, dto);
        return vaAtamaMapper.toDto(updated);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        vaAtamaService.deleteById(id);
    }
}
