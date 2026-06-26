package com.bank.publicinfo.service;

import com.bank.publicinfo.dto.BranchDto;
import com.bank.publicinfo.entity.Branch;
import com.bank.publicinfo.mapper.BranchMapper;
import com.bank.publicinfo.repository.BranchRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BranchServiceImpl implements BranchService {

    private final BranchRepository repository;
    private final BranchMapper mapper;

    public BranchServiceImpl(BranchRepository repository, BranchMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    @Transactional
    public BranchDto create(BranchDto dto) {
        Branch branch = mapper.toEntity(dto);
        branch = repository.save(branch);
        return mapper.toDto(branch);
    }

    @Override
    @Transactional
    public BranchDto update(Long id, BranchDto dto) {
        Branch branch = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Branch with id: " + id + " not found"));
        mapper.updateBranch(dto, branch);
        branch = repository.save(branch);
        return mapper.toDto(branch);
    }

    @Override
    @Transactional(readOnly = true)
    public BranchDto getById(Long id) {
        Branch branch = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Branch with id: " + id + " not found"));
        return mapper.toDto(branch);
    }

    @Override
    @Transactional(readOnly = true)
    public List<BranchDto> getAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Branch with id: " + id + " not found");
        }
        repository.deleteById(id);
    }
}
