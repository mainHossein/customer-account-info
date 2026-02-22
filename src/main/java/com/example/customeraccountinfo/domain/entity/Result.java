package com.example.customeraccountinfo.domain.entity;

import jakarta.persistence.Embedded;


public class Result {
    @Embedded
    private Data data;

    public Result(Data data) {
        this.data = data;
    }

    public Result() {
    }

    public Data getData() {
        return data;
    }

    public void setData(Data data) {
        this.data = data;
    }
}
