package com.example.demo.controller;
import com.example.demo.service.TransferService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/transfer")
public class TransferController {
    @Autowired
    private TransferService transferService;

    @Autowired
    private com.example.demo.mapper.TransferMapper transferMapper;

    @GetMapping
    public List<com.example.demo.dto.TransferDTO> getAll() {
        List<com.example.demo.entity.Transfer> entities = transferService.findAll();
        return entities.stream().map(transferMapper::toDto).toList();
    }

    @GetMapping("/{id}")
    public com.example.demo.dto.TransferDTO getById(@PathVariable Integer id) {
        return transferService.findById(id)
                .map(transferMapper::toDto)
                .orElse(null);
    }

    @PostMapping
    public com.example.demo.dto.TransferDTO create(@RequestBody com.example.demo.dto.TransferDTO dto) {
        com.example.demo.entity.Transfer entity = transferMapper.toEntity(dto);
        com.example.demo.entity.Transfer saved = transferService.save(entity);
        return transferMapper.toDto(saved);
    }

    @PutMapping("/{id}")
    public com.example.demo.dto.TransferDTO update(@PathVariable Integer id, @RequestBody com.example.demo.dto.TransferDTO dto) {
        com.example.demo.entity.Transfer updated = transferService.update(id, dto);
        return transferMapper.toDto(updated);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        transferService.deleteById(id);
    }
}
