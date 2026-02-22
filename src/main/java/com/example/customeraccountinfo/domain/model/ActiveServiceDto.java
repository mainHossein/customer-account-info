package com.example.customeraccountinfo.domain.model;

import java.io.Serializable;
import java.sql.Timestamp;

/**
 * DTO for {@link com.example.customeraccountinfo.domain.entity.ActiveService}
 */

public class ActiveServiceDto implements Serializable {
    Long baseTraffic;
    String serviceType;
    String paymentType;
    Long orderNumber;
    Timestamp orderDate;
    Timestamp activationDate;

    public ActiveServiceDto(Long baseTraffic, String serviceType, String paymentType, Long orderNumber, Timestamp orderDate, Timestamp activationDate) {
        this.baseTraffic = baseTraffic;
        this.serviceType = serviceType;
        this.paymentType = paymentType;
        this.orderNumber = orderNumber;
        this.orderDate = orderDate;
        this.activationDate = activationDate;
    }

    public ActiveServiceDto() {
    }

    public Long getBaseTraffic() {
        return baseTraffic;
    }

    public void setBaseTraffic(Long baseTraffic) {
        this.baseTraffic = baseTraffic;
    }

    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public String getPaymentType() {
        return paymentType;
    }

    public void setPaymentType(String paymentType) {
        this.paymentType = paymentType;
    }

    public Long getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(Long orderNumber) {
        this.orderNumber = orderNumber;
    }

    public Timestamp getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(Timestamp orderDate) {
        this.orderDate = orderDate;
    }

    public Timestamp getActivationDate() {
        return activationDate;
    }

    public void setActivationDate(Timestamp activationDate) {
        this.activationDate = activationDate;
    }
}