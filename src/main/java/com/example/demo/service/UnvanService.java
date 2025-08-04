package com.example.demo.service;

import com.example.demo.entity.Unvan;
import com.example.demo.dto.UnvanDTO;
import com.example.demo.mapper.UnvanMapper;
import com.example.demo.repository.UnvanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UnvanService {

    @Autowired
    private UnvanRepository unvanRepository;

    @Autowired
    private UnvanMapper unvanMapper;

    public List<Unvan> findAll() {
        return unvanRepository.findAll();
    }

    public Optional<Unvan> findById(Integer id) {
        return unvanRepository.findById(id);
    }

    public Unvan save(Unvan unvan) {
        return unvanRepository.save(unvan);
    }

    public Unvan update(Integer id, UnvanDTO dto) {
        Unvan entity = unvanRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Unvan not found"));
        entity.setUnvanId(id);
        unvanMapper.updateEntityFromDto(dto, entity);
        return unvanRepository.save(entity);
    }

    public void deleteById(Integer id) {
        unvanRepository.deleteById(id);
    }
}
