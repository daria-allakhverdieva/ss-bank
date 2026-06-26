package com.bank.publicinfo.mapper;

import com.bank.publicinfo.dto.BankDetailsDto;
import com.bank.publicinfo.entity.BankDetails;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface BankDetailsMapper {

    BankDetailsDto toDto(BankDetails entity);

    BankDetails toEntity(BankDetailsDto dto);

    void updateBankDetails (BankDetailsDto dto, @MappingTarget BankDetails entity);
}
