package com.example.demo.controller;

import com.example.demo.entity.PersonelDonemSonuc;
import com.example.demo.service.PersonelDonemSonucService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/personeldonemsonuc")
public class PersonelDonemSonucController {
    @Autowired
    private PersonelDonemSonucService personelDonemSonucService;

    @Autowired
    private com.example.demo.mapper.PersonelDonemSonucMapper personelDonemSonucMapper;

    @GetMapping
    public List<com.example.demo.dto.PersonelDonemSonucDTO> getAll() {
        List<PersonelDonemSonuc> entities = personelDonemSonucService.findAll();
        return entities.stream().map(personelDonemSonucMapper::toDto).toList();
    }

    @GetMapping("/{id}")
    public com.example.demo.dto.PersonelDonemSonucDTO getById(@PathVariable Integer id) {
        return personelDonemSonucService.findById(id)
                .map(personelDonemSonucMapper::toDto)
                .orElse(null);
    }

    @PostMapping
    public com.example.demo.dto.PersonelDonemSonucDTO create(@RequestBody com.example.demo.dto.PersonelDonemSonucDTO dto) {
        PersonelDonemSonuc entity = personelDonemSonucMapper.toEntity(dto);
        PersonelDonemSonuc saved = personelDonemSonucService.save(entity);
        return personelDonemSonucMapper.toDto(saved);
    }

    @PutMapping("/{id}")
    public com.example.demo.dto.PersonelDonemSonucDTO update(@PathVariable Integer id, @RequestBody com.example.demo.dto.PersonelDonemSonucDTO dto) {
        PersonelDonemSonuc updated = personelDonemSonucService.update(id, dto);
        return personelDonemSonucMapper.toDto(updated);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        personelDonemSonucService.deleteById(id);
    }
}
