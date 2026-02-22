package com.example.customeraccountinfo.domain.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import org.hibernate.annotations.CreationTimestamp;

import java.sql.Timestamp;

@Entity
public class RequestLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long requestId;
    private String insertedVariable;
    private String clientIp;
    private Status status;
    @CreationTimestamp
    private Timestamp requestedAt;

    public RequestLog(String insertedVariable, String clientIp, Status status) {
        this.insertedVariable = insertedVariable;
        if (clientIp.equals("0:0:0:0:0:0:0:1")) {
            this.clientIp = "127.0.0.1";
        }else {
            this.clientIp = clientIp;
        }
        this.status = status;
    }

    public RequestLog() {}

    public Long getRequestId() {
        return requestId;
    }

    public void setRequestId(Long requestId) {
        this.requestId = requestId;
    }

    public String getInsertedVariable() {
        return insertedVariable;
    }

    public void setInsertedVariable(String insertedVariable) {
        this.insertedVariable = insertedVariable;
    }

    public String getClientIp() {
        return clientIp;
    }

    public void setClientIp(String clientIp) {
        this.clientIp = clientIp;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Timestamp getRequestedAt() {
        return requestedAt;
    }

    public void setRequestedAt(Timestamp requestedAt) {
        this.requestedAt = requestedAt;
    }
}
