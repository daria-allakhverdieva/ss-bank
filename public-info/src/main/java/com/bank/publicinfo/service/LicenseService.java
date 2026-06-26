package com.bank.publicinfo.service;

import com.bank.publicinfo.dto.LicenseDto;

import java.util.List;

public interface LicenseService {
    LicenseDto create(LicenseDto dto);
    LicenseDto update(Long id, LicenseDto dto);
    LicenseDto getById(Long id);
    List<LicenseDto> getAll();
    void delete(Long id);
}
