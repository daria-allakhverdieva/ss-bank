package com.bank.publicinfo.service;

import com.bank.publicinfo.dto.AtmDto;
import com.bank.publicinfo.dto.BranchDto;
import org.springframework.stereotype.Service;

import java.util.List;

public interface AtmService {
    AtmDto create(AtmDto dto);
    AtmDto update(Long id, AtmDto dto);
    AtmDto getById(Long id);
    List<AtmDto> getAll();
    void delete(Long id);
}
