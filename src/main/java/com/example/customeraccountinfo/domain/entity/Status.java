package com.example.customeraccountinfo.domain.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class Status {
    @Column(name = "status_code")
    private Integer code;
    @Column(name = "status_message")
    private String message;

    public Status(Integer code, String message) {
        this.code = code;
        this.message = message;
    }

    public Status() {
    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
