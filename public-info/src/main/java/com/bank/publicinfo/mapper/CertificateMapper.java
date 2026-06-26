package com.bank.publicinfo.mapper;

import com.bank.publicinfo.dto.CertificateDto;
import com.bank.publicinfo.entity.Certificate;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface CertificateMapper {

    @Mapping(source = "bank.id", target = "bankId")
    CertificateDto toDto(Certificate entity);

    @Mapping(source = "bankId", target = "bank.id")
    Certificate toEntity(CertificateDto dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(source = "bankId", target = "bank.id")
    void updateCertificate(CertificateDto dto, @MappingTarget Certificate entity);
}
