package com.example.demo.service;

import com.example.demo.entity.Org;
import com.example.demo.repository.OrgRepository;
import com.example.demo.dto.OrgDTO;
import com.example.demo.mapper.OrgMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrgService {

    @Autowired
    private OrgRepository orgRepository;

    @Autowired
    private OrgMapper orgMapper;

    public List<Org> findAll() {
        return orgRepository.findAll();
    }

    public Optional<Org> findById(Integer id) {
        return orgRepository.findById(id);
    }

    public Org save(Org org) {
        return orgRepository.save(org);
    }

    public Org update(Integer id, OrgDTO dto) {
        Org entity = orgRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Org not found"));
        entity.setOrgId(id);
        orgMapper.updateEntityFromDto(dto, entity);
        return orgRepository.save(entity);
    }

    public void deleteById(Integer id) {
        orgRepository.deleteById(id);
    }
}
