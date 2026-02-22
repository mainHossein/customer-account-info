package com.example.customeraccountinfo.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.crossstore.ChangeSetPersister;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@SpringBootTest
class InformationServiceImplTest {
    @Autowired
    InformationService informationService;

    @Test
    void getByTrueNumber() throws ChangeSetPersister.NotFoundException {
        //with correct number
        assertThat(informationService.getByNumber(212278459)).isNotNull();
        //with wrong number
        assertThat(informationService.getByNumber(212278452)).isNull();
    }

}