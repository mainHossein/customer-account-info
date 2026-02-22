package com.example.customeraccountinfo.domain.entity;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Timestamp;


@Embeddable
public class ActiveService {
    private Long baseTraffic;
    private String serviceType;
    private String paymentType;
    private Long orderNumber;
    private Timestamp orderDate;
    private Timestamp activationDate;

    public ActiveService(Long baseTraffic, String serviceType, String paymentType, Long orderNumber, Timestamp orderDate, Timestamp activationDate) {
        this.baseTraffic = baseTraffic;
        this.serviceType = serviceType;
        this.paymentType = paymentType;
        this.orderNumber = orderNumber;
        this.orderDate = orderDate;
        this.activationDate = activationDate;
    }

    public ActiveService() {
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
