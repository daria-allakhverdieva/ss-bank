package com.bank.publicinfo.service;

import com.bank.publicinfo.dto.BranchDto;

import java.util.List;

public interface BranchService {
    BranchDto create(BranchDto dto);
    BranchDto update(Long id, BranchDto dto);
    BranchDto getById(Long id);
    List<BranchDto> getAll();
    void delete(Long id);
}
