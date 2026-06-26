package com.bank.publicinfo.service;

import com.bank.publicinfo.dto.LicenseDto;
import com.bank.publicinfo.entity.License;
import com.bank.publicinfo.mapper.LicenseMapper;
import com.bank.publicinfo.repository.LicenseRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public class LicenseServiceImpl implements LicenseService {

    private final LicenseRepository repository;
    private final LicenseMapper mapper;

    public LicenseServiceImpl(LicenseRepository repository, LicenseMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    @Transactional
    public LicenseDto create(LicenseDto dto) {
        License license = mapper.toEntity(dto);
        license = repository.save(license);
        return mapper.toDto(license);
    }

    @Override
    @Transactional
    public LicenseDto update(Long id, LicenseDto dto) {
        License license = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("License with id: " + id + " not found"));
        mapper.updateLicense(dto, license);
        license = repository.save(license);
        return mapper.toDto(license);
    }

    @Override
    @Transactional(readOnly = true)
    public LicenseDto getById(Long id) {
        License license = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("License with id: " + id + " not found"));
        return mapper.toDto(license);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LicenseDto> getAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("License with id: " + id + " not found");
        }
        repository.deleteById(id);
    }
}
