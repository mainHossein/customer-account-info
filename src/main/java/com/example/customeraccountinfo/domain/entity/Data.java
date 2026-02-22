package com.example.customeraccountinfo.domain.entity;

import com.example.customeraccountinfo.domain.model.InformationDto;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;


@Embeddable
public class Data {
    private Long requestId;
    @Embedded
    private InformationDto information;
    @Embedded
    private Status status;

    public Data(Long requestId, InformationDto information, Status status) {
        this.requestId = requestId;
        this.information = information;
        this.status = status;
    }

    public Data() {
    }

    public Long getRequestId() {
        return requestId;
    }

    public void setRequestId(Long requestId) {
        this.requestId = requestId;
    }

    public InformationDto getInformation() {
        return information;
    }

    public void setInformation(InformationDto information) {
        this.information = information;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }
}
