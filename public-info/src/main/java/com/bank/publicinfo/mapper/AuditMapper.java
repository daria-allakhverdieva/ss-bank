package com.bank.publicinfo.mapper;


import com.bank.publicinfo.dto.AuditDto;
import com.bank.publicinfo.entity.Audit;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AuditMapper {
    AuditDto toDto (Audit entity);
    Audit toEntity(AuditDto dto);
}
