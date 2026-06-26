package com.bank.publicinfo.service;

import com.bank.publicinfo.dto.BankDetailsDto;

import java.util.List;

public interface BankDetailsService {
    BankDetailsDto create(BankDetailsDto dto);
    BankDetailsDto update(Long id, BankDetailsDto dto);
    BankDetailsDto getById(Long id);
    List<BankDetailsDto> getAll();
    void delete(Long id);
}
