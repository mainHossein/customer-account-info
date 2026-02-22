package com.example.customeraccountinfo.service;

import com.example.customeraccountinfo.domain.model.InformationDto;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface InformationService {
    InformationDto getByNumber(long tellNumber) throws ChangeSetPersister.NotFoundException;
}
