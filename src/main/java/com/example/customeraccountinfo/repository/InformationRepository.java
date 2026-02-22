package com.example.customeraccountinfo.repository;

import com.example.customeraccountinfo.domain.entity.Information;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InformationRepository extends JpaRepository<Information, Long> {
}
