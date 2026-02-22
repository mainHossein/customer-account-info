package com.example.customeraccountinfo.domain.model;

import java.io.Serializable;

/**
 * DTO for {@link com.example.customeraccountinfo.domain.entity.TimeCredit}
 */

public class TimeCreditDto implements Serializable {
    Boolean creditStatus;
    Long remainCredit;

    public TimeCreditDto(Boolean creditStatus, Long remainCredit) {
        this.creditStatus = creditStatus;
        this.remainCredit = remainCredit;
    }

    public TimeCreditDto() {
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