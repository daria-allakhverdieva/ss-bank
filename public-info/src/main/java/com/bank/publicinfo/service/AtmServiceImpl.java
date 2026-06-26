package com.bank.publicinfo.service;

import com.bank.publicinfo.dto.AtmDto;
import com.bank.publicinfo.entity.Atm;
import com.bank.publicinfo.mapper.AtmMapper;
import com.bank.publicinfo.repository.AtmRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AtmServiceImpl implements AtmService {

    private final AtmRepository repository;
    private final AtmMapper mapper;

    public AtmServiceImpl(AtmRepository repository, AtmMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public AtmDto create(AtmDto dto) {
        Atm atm = mapper.toEntity(dto);
        atm = repository.save(atm);
        return mapper.toDto(atm);
    }

    @Override
    public AtmDto update(Long id, AtmDto dto) {
        Atm atm = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Atm with id: " + id + " not found"));
        mapper.updateAtm(dto, atm);
        atm = repository.save(atm);
        return mapper.toDto(atm);
    }

    @Override
    public AtmDto getById(Long id) {
        Atm atm = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Atm with id: " + id + " not found"));
        return mapper.toDto(atm);
    }

    @Override
    public List<AtmDto> getAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Atm with id: " + id + " not found");
        }
        repository.deleteById(id);
    }
}
