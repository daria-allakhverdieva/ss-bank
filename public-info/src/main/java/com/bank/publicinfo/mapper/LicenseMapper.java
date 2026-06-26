package com.bank.publicinfo.mapper;

import com.bank.publicinfo.dto.LicenseDto;
import com.bank.publicinfo.entity.License;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface LicenseMapper {
    @Mapping(source = "bank.id", target = "bankId")
    LicenseDto toDto(License entity);

    @Mapping(source = "bankId", target = "bank.id")
    License toEntity(LicenseDto dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(source = "bankId", target = "bank.id")
    void updateLicense(LicenseDto dto, @MappingTarget License entity);
}
