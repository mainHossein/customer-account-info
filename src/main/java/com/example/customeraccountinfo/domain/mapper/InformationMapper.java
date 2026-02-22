package com.example.customeraccountinfo.domain.mapper;

import com.example.customeraccountinfo.domain.entity.Information;
import com.example.customeraccountinfo.domain.model.InformationDto;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface InformationMapper {
    Information dtoTo(InformationDto informationDto);
    InformationDto toDto(Information information);
}
