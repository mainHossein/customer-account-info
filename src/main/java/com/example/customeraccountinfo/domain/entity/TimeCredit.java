package com.example.customeraccountinfo.domain.entity;

import jakarta.persistence.Embeddable;

@Embeddable
public class TimeCredit {
    private Boolean creditStatus;
    private Long remainCredit;

    public TimeCredit(Boolean creditStatus, Long remainCredit) {
        this.creditStatus = creditStatus;
        this.remainCredit = remainCredit;
    }

    public TimeCredit() {
    }

    public Boolean getCreditStatus() {
        return creditStatus;
    }

    public void setCreditStatus(Boolean creditStatus) {
        this.creditStatus = creditStatus;
    }

    public Long getRemainCredit() {
        return remainCredit;
    }

    public void setRemainCredit(Long remainCredit) {
        this.remainCredit = remainCredit;
    }
}
