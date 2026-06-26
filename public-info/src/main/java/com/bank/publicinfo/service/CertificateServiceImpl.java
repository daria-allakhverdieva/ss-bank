package com.bank.publicinfo.service;

import com.bank.publicinfo.dto.CertificateDto;
import com.bank.publicinfo.entity.Certificate;
import com.bank.publicinfo.mapper.CertificateMapper;
import com.bank.publicinfo.repository.CertificateRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public class CertificateServiceImpl implements CertificateService {
    private final CertificateRepository repository;
    private final CertificateMapper mapper;

    public CertificateServiceImpl(CertificateRepository repository, CertificateMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    @Transactional
    public CertificateDto create(CertificateDto dto) {
        Certificate certificate = mapper.toEntity(dto);
        certificate = repository.save(certificate);
        return mapper.toDto(certificate);
    }

    @Override
    @Transactional
    public CertificateDto update(Long id, CertificateDto dto) {
        Certificate certificate = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Certificate with id: " + id + " not found"));
        mapper.updateCertificate(dto, certificate);
        certificate = repository.save(certificate);
        return mapper.toDto(certificate);
    }

    @Override
    @Transactional(readOnly = true)
    public CertificateDto getById(Long id) {
        Certificate certificate = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Certificate with id: " + id + " not found"));
        return mapper.toDto(certificate);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CertificateDto> getAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Certificate with id: " + id + " not found");
        }
        repository.deleteById(id);
    }
}
