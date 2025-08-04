package com.example.demo.service;

import com.example.demo.dto.ParametrelerDTO;
import com.example.demo.entity.Parametreler;
import com.example.demo.mapper.ParametrelerMapper;
import com.example.demo.repository.ParametrelerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ParametrelerService {

    @Autowired
    private ParametrelerRepository parametrelerRepository;

    @Autowired
    private ParametrelerMapper parametrelerMapper;

    public List<Parametreler> findAll() {
        return parametrelerRepository.findAll();
    }

    public Optional<Parametreler> findById(Long id) {
        return parametrelerRepository.findById(id);
    }

    public Parametreler save(Parametreler parametreler) {
        return parametrelerRepository.save(parametreler);
    }

    public Parametreler update(Long id, ParametrelerDTO dto) {
        Parametreler entity = parametrelerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Parametreler not found"));
        parametrelerMapper.updateEntityFromDto(dto, entity);
        return parametrelerRepository.save(entity);
    }

    public void deleteById(Long id) {
        parametrelerRepository.deleteById(id);
    }
}
