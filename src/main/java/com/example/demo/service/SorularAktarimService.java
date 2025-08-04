package com.example.demo.service;

import com.example.demo.entity.SorularAktarim;
import com.example.demo.repository.SorularAktarimRepository;
import com.example.demo.dto.SorularAktarimDTO;
import com.example.demo.mapper.SorularAktarimMapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SorularAktarimService {

    @Autowired
    private SorularAktarimRepository sorularAktarimRepository;

    @Autowired
    private SorularAktarimMapper sorularAktarimMapper;

    public List<SorularAktarim> findAll() {
        return sorularAktarimRepository.findAll();
    }

    public Optional<SorularAktarim> findById(Integer id) {
        return sorularAktarimRepository.findById(id);
    }

    public SorularAktarim save(SorularAktarim sorularAktarim) {
        return sorularAktarimRepository.save(sorularAktarim);
    }

    public SorularAktarim update(Integer id, SorularAktarimDTO dto) {
        SorularAktarim entity = sorularAktarimRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("SorularAktarim not found"));
        entity.setSiraNo(id); // PK alanı güncelleniyorsa burada setleniyor
        sorularAktarimMapper.updateEntityFromDto(dto, entity);
        return sorularAktarimRepository.save(entity);
    }

    public void deleteById(Integer id) {
        sorularAktarimRepository.deleteById(id);
    }
}
