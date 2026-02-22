package com.example.customeraccountinfo.domain.entity;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.sql.Date;
import java.sql.Timestamp;

@Entity
public class Information {
    @Id
    private Long telNumber;
    private Boolean online;
    private Boolean expire;
    private Boolean locked;
    private Long credit;
    private Long deposit;
    private Date firstLoginDateTime;
    private Date realLoginDateTime;
    private String staticIp;
    private String routeIp;
    private String netUserName;
    private String netPassword;
    @Embedded
    private OnlineInfo onlineInfo;
    private String lockReason;
    private Long creditLimit;
    private String status;
    private Boolean multiLogin;
    private Timestamp expiredDateTime;
    private String limitMac;
    private Long limitPort;
    private String AAAGroup;
    @Embedded
    private ActiveService activeService;
    @Embedded
    private TimeCredit timeCredit;
    private Long codeControl;
    private String title;

    public Information(Long telNumber, Boolean online, Boolean expire, Boolean locked, Long credit, Long deposit, Date firstLoginDateTime, Date realLoginDateTime, String staticIp, String routeIp, String netUserName, String netPassword, OnlineInfo onlineInfo, String lockReason, Long creditLimit, String status, Boolean multiLogin, Timestamp expiredDateTime, String limitMac, Long limitPort, String AAAGroup, ActiveService activeService, TimeCredit timeCredit, Long codeControl, String title) {
        this.telNumber = telNumber;
        this.online = online;
        this.expire = expire;
        this.locked = locked;
        this.credit = credit;
        this.deposit = deposit;
        this.firstLoginDateTime = firstLoginDateTime;
        this.realLoginDateTime = realLoginDateTime;
        this.staticIp = staticIp;
        this.routeIp = routeIp;
        this.netUserName = netUserName;
        this.netPassword = netPassword;
        this.onlineInfo = onlineInfo;
        this.lockReason = lockReason;
        this.creditLimit = creditLimit;
        this.status = status;
        this.multiLogin = multiLogin;
        this.expiredDateTime = expiredDateTime;
        this.limitMac = limitMac;
        this.limitPort = limitPort;
        this.AAAGroup = AAAGroup;
        this.activeService = activeService;
        this.timeCredit = timeCredit;
        this.codeControl = codeControl;
        this.title = title;
    }

    public Information() {
    }

    public Long getTelNumber() {
        return telNumber;
    }

    public void setTelNumber(Long telNumber) {
        this.telNumber = telNumber;
    }

    public Boolean getOnline() {
        return online;
    }

    public void setOnline(Boolean online) {
        this.online = online;
    }

    public Boolean getExpire() {
        return expire;
    }

    public void setExpire(Boolean expire) {
        this.expire = expire;
    }

    public Boolean getLocked() {
        return locked;
    }

    public void setLocked(Boolean locked) {
        this.locked = locked;
    }

    public Long getCredit() {
        return credit;
    }

    public void setCredit(Long credit) {
        this.credit = credit;
    }

    public Long getDeposit() {
        return deposit;
    }

    public void setDeposit(Long deposit) {
        this.deposit = deposit;
    }

    public Date getFirstLoginDateTime() {
        return firstLoginDateTime;
    }

    public void setFirstLoginDateTime(Date firstLoginDateTime) {
        this.firstLoginDateTime = firstLoginDateTime;
    }

    public Date getRealLoginDateTime() {
        return realLoginDateTime;
    }

    public void setRealLoginDateTime(Date realLoginDateTime) {
        this.realLoginDateTime = realLoginDateTime;
    }

    public String getStaticIp() {
        return staticIp;
    }

    public void setStaticIp(String staticIp) {
        this.staticIp = staticIp;
    }

    public String getRouteIp() {
        return routeIp;
    }

    public void setRouteIp(String routeIp) {
        this.routeIp = routeIp;
    }

    public String getNetUserName() {
        return netUserName;
    }

    public void setNetUserName(String netUserName) {
        this.netUserName = netUserName;
    }

    public String getNetPassword() {
        return netPassword;
    }

    public void setNetPassword(String netPassword) {
        this.netPassword = netPassword;
    }

    public OnlineInfo getOnlineInfo() {
        return onlineInfo;
    }

    public void setOnlineInfo(OnlineInfo onlineInfo) {
        this.onlineInfo = onlineInfo;
    }

    public String getLockReason() {
        return lockReason;
    }

    public void setLockReason(String lockReason) {
        this.lockReason = lockReason;
    }

    public Long getCreditLimit() {
        return creditLimit;
    }

    public void setCreditLimit(Long creditLimit) {
        this.creditLimit = creditLimit;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Boolean getMultiLogin() {
        return multiLogin;
    }

    public void setMultiLogin(Boolean multiLogin) {
        this.multiLogin = multiLogin;
    }

    public Timestamp getExpiredDateTime() {
        return expiredDateTime;
    }

    public void setExpiredDateTime(Timestamp expiredDateTime) {
        this.expiredDateTime = expiredDateTime;
    }

    public String getLimitMac() {
        return limitMac;
    }

    public void setLimitMac(String limitMac) {
        this.limitMac = limitMac;
    }

    public Long getLimitPort() {
        return limitPort;
    }

    public void setLimitPort(Long limitPort) {
        this.limitPort = limitPort;
    }

    public String getAAAGroup() {
        return AAAGroup;
    }

    public void setAAAGroup(String AAAGroup) {
        this.AAAGroup = AAAGroup;
    }

    public ActiveService getActiveService() {
        return activeService;
    }

    public void setActiveService(ActiveService activeService) {
        this.activeService = activeService;
    }

    public TimeCredit getTimeCredit() {
        return timeCredit;
    }

    public void setTimeCredit(TimeCredit timeCredit) {
        this.timeCredit = timeCredit;
    }

    public Long getCodeControl() {
        return codeControl;
    }

    public void setCodeControl(Long codeControl) {
        this.codeControl = codeControl;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
