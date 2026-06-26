package com.bank.publicinfo.service;

import com.bank.publicinfo.dto.CertificateDto;
import java.util.List;

public interface CertificateService {
    CertificateDto create(CertificateDto dto);
    CertificateDto update(Long id, CertificateDto dto);
    CertificateDto getById(Long id);
    List<CertificateDto> getAll();
    void delete(Long id);
}
