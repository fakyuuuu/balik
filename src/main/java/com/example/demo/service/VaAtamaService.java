package com.example.demo.service;

import com.example.demo.entity.VaAtama;
import com.example.demo.repository.VaAtamaRepository;
import com.example.demo.dto.VaAtamaDTO;
import com.example.demo.mapper.VaAtamaMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VaAtamaService {

    @Autowired
    private VaAtamaRepository vaAtamaRepository;

    @Autowired
    private VaAtamaMapper vaAtamaMapper;

    public List<VaAtama> findAll() {
        return vaAtamaRepository.findAll();
    }

    public Optional<VaAtama> findById(Integer id) {
        return vaAtamaRepository.findById(id);
    }

    public VaAtama save(VaAtama vaAtama) {
        return vaAtamaRepository.save(vaAtama);
    }

    public VaAtama update(Integer id, VaAtamaDTO dto) {
        VaAtama entity = vaAtamaRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("VaAtama not found"));
        entity.setVaAtamaId(id);
        vaAtamaMapper.updateEntityFromDto(dto, entity);
        return vaAtamaRepository.save(entity);
    }

    public void deleteById(Integer id) {
        vaAtamaRepository.deleteById(id);
    }
}
