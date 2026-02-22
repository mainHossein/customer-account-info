package com.example.customeraccountinfo.domain.entity;

import jakarta.persistence.Embeddable;

@Embeddable
public class OnlineInfo {
    private String IP;
    private String BRAS;
    private String VLAN;
    private String MAC;
    private String time;
    private String failed;

    public OnlineInfo(String IP, String BRAS, String VLAN, String MAC, String time, String failed) {
        this.IP = IP;
        this.BRAS = BRAS;
        this.VLAN = VLAN;
        this.MAC = MAC;
        this.time = time;
        this.failed = failed;
    }

    public OnlineInfo() {
    }

    public String getIP() {
        return IP;
    }

    public void setIP(String IP) {
        this.IP = IP;
    }

    public String getBRAS() {
        return BRAS;
    }

    public void setBRAS(String BRAS) {
        this.BRAS = BRAS;
    }

    public String getVLAN() {
        return VLAN;
    }

    public void setVLAN(String VLAN) {
        this.VLAN = VLAN;
    }

    public String getMAC() {
        return MAC;
    }

    public void setMAC(String MAC) {
        this.MAC = MAC;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getFailed() {
        return failed;
    }

    public void setFailed(String failed) {
        this.failed = failed;
    }
}
