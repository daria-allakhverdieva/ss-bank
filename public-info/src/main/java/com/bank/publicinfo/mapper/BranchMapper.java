package com.bank.publicinfo.mapper;

import com.bank.publicinfo.dto.BankDetailsDto;
import com.bank.publicinfo.dto.BranchDto;
import com.bank.publicinfo.entity.BankDetails;
import com.bank.publicinfo.entity.Branch;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface BranchMapper {

    @Mapping(source = "bank.id", target = "bankId")
    BranchDto toDto(Branch entity);

    @Mapping(source = "bankId", target = "bank.id")
    Branch toEntity(BranchDto dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(source = "bankId", target = "bank.id")
    void updateBranch (BranchDto dto, @MappingTarget Branch entity);
}
