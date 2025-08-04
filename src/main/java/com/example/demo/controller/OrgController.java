	package com.example.demo.controller;

import com.example.demo.dto.OrgDTO;
import com.example.demo.entity.Org;
import com.example.demo.mapper.OrgMapper;
import com.example.demo.service.OrgService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/org")
public class OrgController {

    @Autowired
    private OrgService orgService;

    @Autowired
    private OrgMapper orgMapper;

    @GetMapping
    public List<OrgDTO> getAll() {
        List<Org> entities = orgService.findAll();
        return entities.stream()
                .map(orgMapper::toDto)
                .toList();
    }

    @GetMapping("/{id}")
    public OrgDTO getById(@PathVariable Integer id) {
        return orgService.findById(id)
                .map(orgMapper::toDto)
                .orElse(null);
    }

    @PostMapping
    public OrgDTO create(@RequestBody OrgDTO dto) {
        Org entity = orgMapper.toEntity(dto);
        Org saved = orgService.save(entity);
        return orgMapper.toDto(saved);
    }

    @PutMapping("/{id}")
    public OrgDTO update(@PathVariable Integer id, @RequestBody OrgDTO dto) {
        Org updated = orgService.update(id, dto);
        return orgMapper.toDto(updated);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        orgService.deleteById(id);
    }
}
