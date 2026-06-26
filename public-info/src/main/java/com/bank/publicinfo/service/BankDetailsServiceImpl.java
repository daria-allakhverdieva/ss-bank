package com.bank.publicinfo.service;

import com.bank.publicinfo.dto.BankDetailsDto;
import com.bank.publicinfo.entity.BankDetails;
import com.bank.publicinfo.mapper.BankDetailsMapper;
import com.bank.publicinfo.repository.BankDetailsRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BankDetailsServiceImpl implements BankDetailsService {

    private final BankDetailsRepository repository;
    private final BankDetailsMapper mapper;

    public BankDetailsServiceImpl(BankDetailsRepository repository, BankDetailsMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    @Transactional
    public BankDetailsDto create(BankDetailsDto dto) {
        BankDetails bankDetails = mapper.toEntity(dto);
        bankDetails = repository.save(bankDetails);
        return mapper.toDto(bankDetails);
    }

    @Override
    @Transactional
    public BankDetailsDto update(Long id, BankDetailsDto dto) {
        BankDetails bankDetails = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bank with id: " + id + " not found"));
        mapper.updateBankDetails(dto, bankDetails);
        bankDetails = repository.save(bankDetails);
        return mapper.toDto(bankDetails);
    }

    @Override
    @Transactional(readOnly = true)
    public BankDetailsDto getById(Long id) {
        BankDetails bankDetails = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bank with id: " + id + " not found"));
        return mapper.toDto(bankDetails);
    }

    @Override
    @Transactional(readOnly = true)
    public List<BankDetailsDto> getAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Bank with id: " + id + " not found");
        }
        repository.deleteById(id);
    }
}
