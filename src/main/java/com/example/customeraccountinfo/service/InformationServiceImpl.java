package com.example.customeraccountinfo.service;

import com.example.customeraccountinfo.domain.entity.Information;
import com.example.customeraccountinfo.domain.mapper.InformationMapper;
import com.example.customeraccountinfo.domain.model.InformationDto;
import com.example.customeraccountinfo.repository.InformationRepository;
import org.springframework.stereotype.Service;

@Service
public class InformationServiceImpl implements InformationService {
    private final InformationRepository informationRepository;
    private final InformationMapper mapper;

    public InformationServiceImpl(InformationRepository informationRepository, InformationMapper mapper) {
        this.informationRepository = informationRepository;
        this.mapper = mapper;
    }
    @Override
    public InformationDto getByNumber(long tellNumber) {
        Information information = informationRepository.findById(tellNumber).orElse(null);
        return mapper.toDto(information);
    }
}
