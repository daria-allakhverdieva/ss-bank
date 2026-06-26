package com.bank.publicinfo.mapper;

import com.bank.publicinfo.dto.AtmDto;
import com.bank.publicinfo.entity.Atm;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface AtmMapper {
    @Mapping(source = "bank.id", target = "bankId")
    AtmDto toDto(Atm entity);

    @Mapping(source = "bankId", target = "bank.id")
    Atm toEntity(AtmDto dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(source = "bankId", target = "bank.id")
    void updateAtm(AtmDto dto, @MappingTarget Atm entity);

}
