package com.example.customeraccountinfo.repository;

import com.example.customeraccountinfo.domain.entity.RequestLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RequestLogRepository extends JpaRepository<RequestLog, Long> {
}
