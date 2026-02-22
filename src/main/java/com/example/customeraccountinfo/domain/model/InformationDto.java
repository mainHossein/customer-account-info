package com.example.customeraccountinfo.domain.model;

import com.example.customeraccountinfo.domain.entity.Information;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.sql.Date;
import java.sql.Timestamp;

/**
 * DTO for {@link Information}
 */

@Embeddable
public class InformationDto implements Serializable {
    Long telNumber;
    Boolean online;
    Boolean expire;
    Boolean locked;
    Long credit;
    Long deposit;
    Date firstLoginDateTime;
    Date realLoginDateTime;
    String staticIp;
    String routeIp;
    String netUserName;
    String netPassword;
    OnlineInfoDto onlineInfo;
    String lockReason;
    Long creditLimit;
    String status;
    Boolean multiLogin;
    Timestamp expiredDateTime;
    String limitMac;
    Long limitPort;
    String AAAGroup;
    ActiveServiceDto activeService;
    TimeCreditDto timeCredit;
    Long codeControl;
    String title;

    public InformationDto(Long telNumber, Boolean online, Boolean expire, Boolean locked, Long credit, Long deposit, Date firstLoginDateTime, Date realLoginDateTime, String staticIp, String routeIp, String netUserName, String netPassword, OnlineInfoDto onlineInfo, String lockReason, Long creditLimit, String status, Boolean multiLogin, Timestamp expiredDateTime, String limitMac, Long limitPort, String AAAGroup, ActiveServiceDto activeService, TimeCreditDto timeCredit, Long codeControl, String title) {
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

    public InformationDto() {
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

    public OnlineInfoDto getOnlineInfo() {
        return onlineInfo;
    }

    public void setOnlineInfo(OnlineInfoDto onlineInfo) {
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

    public ActiveServiceDto getActiveService() {
        return activeService;
    }

    public void setActiveService(ActiveServiceDto activeService) {
        this.activeService = activeService;
    }

    public TimeCreditDto getTimeCredit() {
        return timeCredit;
    }

    public void setTimeCredit(TimeCreditDto timeCredit) {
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