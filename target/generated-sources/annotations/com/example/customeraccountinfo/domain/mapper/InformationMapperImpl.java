package com.example.customeraccountinfo.domain.mapper;

import com.example.customeraccountinfo.domain.entity.ActiveService;
import com.example.customeraccountinfo.domain.entity.Information;
import com.example.customeraccountinfo.domain.entity.OnlineInfo;
import com.example.customeraccountinfo.domain.entity.TimeCredit;
import com.example.customeraccountinfo.domain.model.ActiveServiceDto;
import com.example.customeraccountinfo.domain.model.InformationDto;
import com.example.customeraccountinfo.domain.model.OnlineInfoDto;
import com.example.customeraccountinfo.domain.model.TimeCreditDto;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-02-21T21:49:07+0330",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.18 (Ubuntu)"
)
@Component
public class InformationMapperImpl implements InformationMapper {

    @Override
    public Information dtoTo(InformationDto informationDto) {
        if ( informationDto == null ) {
            return null;
        }

        Information information = new Information();

        information.setTelNumber( informationDto.getTelNumber() );
        information.setOnline( informationDto.getOnline() );
        information.setExpire( informationDto.getExpire() );
        information.setLocked( informationDto.getLocked() );
        information.setCredit( informationDto.getCredit() );
        information.setDeposit( informationDto.getDeposit() );
        information.setFirstLoginDateTime( informationDto.getFirstLoginDateTime() );
        information.setRealLoginDateTime( informationDto.getRealLoginDateTime() );
        information.setStaticIp( informationDto.getStaticIp() );
        information.setRouteIp( informationDto.getRouteIp() );
        information.setNetUserName( informationDto.getNetUserName() );
        information.setNetPassword( informationDto.getNetPassword() );
        information.setOnlineInfo( onlineInfoDtoToOnlineInfo( informationDto.getOnlineInfo() ) );
        information.setLockReason( informationDto.getLockReason() );
        information.setCreditLimit( informationDto.getCreditLimit() );
        information.setStatus( informationDto.getStatus() );
        information.setMultiLogin( informationDto.getMultiLogin() );
        information.setExpiredDateTime( informationDto.getExpiredDateTime() );
        information.setLimitMac( informationDto.getLimitMac() );
        information.setLimitPort( informationDto.getLimitPort() );
        information.setAAAGroup( informationDto.getAAAGroup() );
        information.setActiveService( activeServiceDtoToActiveService( informationDto.getActiveService() ) );
        information.setTimeCredit( timeCreditDtoToTimeCredit( informationDto.getTimeCredit() ) );
        information.setCodeControl( informationDto.getCodeControl() );
        information.setTitle( informationDto.getTitle() );

        return information;
    }

    @Override
    public InformationDto toDto(Information information) {
        if ( information == null ) {
            return null;
        }

        InformationDto informationDto = new InformationDto();

        informationDto.setTelNumber( information.getTelNumber() );
        informationDto.setOnline( information.getOnline() );
        informationDto.setExpire( information.getExpire() );
        informationDto.setLocked( information.getLocked() );
        informationDto.setCredit( information.getCredit() );
        informationDto.setDeposit( information.getDeposit() );
        informationDto.setFirstLoginDateTime( information.getFirstLoginDateTime() );
        informationDto.setRealLoginDateTime( information.getRealLoginDateTime() );
        informationDto.setStaticIp( information.getStaticIp() );
        informationDto.setRouteIp( information.getRouteIp() );
        informationDto.setNetUserName( information.getNetUserName() );
        informationDto.setNetPassword( information.getNetPassword() );
        informationDto.setOnlineInfo( onlineInfoToOnlineInfoDto( information.getOnlineInfo() ) );
        informationDto.setLockReason( information.getLockReason() );
        informationDto.setCreditLimit( information.getCreditLimit() );
        informationDto.setStatus( information.getStatus() );
        informationDto.setMultiLogin( information.getMultiLogin() );
        informationDto.setExpiredDateTime( information.getExpiredDateTime() );
        informationDto.setLimitMac( information.getLimitMac() );
        informationDto.setLimitPort( information.getLimitPort() );
        informationDto.setAAAGroup( information.getAAAGroup() );
        informationDto.setActiveService( activeServiceToActiveServiceDto( information.getActiveService() ) );
        informationDto.setTimeCredit( timeCreditToTimeCreditDto( information.getTimeCredit() ) );
        informationDto.setCodeControl( information.getCodeControl() );
        informationDto.setTitle( information.getTitle() );

        return informationDto;
    }

    protected OnlineInfo onlineInfoDtoToOnlineInfo(OnlineInfoDto onlineInfoDto) {
        if ( onlineInfoDto == null ) {
            return null;
        }

        OnlineInfo onlineInfo = new OnlineInfo();

        onlineInfo.setIP( onlineInfoDto.getIP() );
        onlineInfo.setBRAS( onlineInfoDto.getBRAS() );
        onlineInfo.setVLAN( onlineInfoDto.getVLAN() );
        onlineInfo.setMAC( onlineInfoDto.getMAC() );
        onlineInfo.setTime( onlineInfoDto.getTime() );
        onlineInfo.setFailed( onlineInfoDto.getFailed() );

        return onlineInfo;
    }

    protected ActiveService activeServiceDtoToActiveService(ActiveServiceDto activeServiceDto) {
        if ( activeServiceDto == null ) {
            return null;
        }

        ActiveService activeService = new ActiveService();

        activeService.setBaseTraffic( activeServiceDto.getBaseTraffic() );
        activeService.setServiceType( activeServiceDto.getServiceType() );
        activeService.setPaymentType( activeServiceDto.getPaymentType() );
        activeService.setOrderNumber( activeServiceDto.getOrderNumber() );
        activeService.setOrderDate( activeServiceDto.getOrderDate() );
        activeService.setActivationDate( activeServiceDto.getActivationDate() );

        return activeService;
    }

    protected TimeCredit timeCreditDtoToTimeCredit(TimeCreditDto timeCreditDto) {
        if ( timeCreditDto == null ) {
            return null;
        }

        TimeCredit timeCredit = new TimeCredit();

        timeCredit.setCreditStatus( timeCreditDto.getCreditStatus() );
        timeCredit.setRemainCredit( timeCreditDto.getRemainCredit() );

        return timeCredit;
    }

    protected OnlineInfoDto onlineInfoToOnlineInfoDto(OnlineInfo onlineInfo) {
        if ( onlineInfo == null ) {
            return null;
        }

        OnlineInfoDto onlineInfoDto = new OnlineInfoDto();

        onlineInfoDto.setIP( onlineInfo.getIP() );
        onlineInfoDto.setBRAS( onlineInfo.getBRAS() );
        onlineInfoDto.setVLAN( onlineInfo.getVLAN() );
        onlineInfoDto.setMAC( onlineInfo.getMAC() );
        onlineInfoDto.setTime( onlineInfo.getTime() );
        onlineInfoDto.setFailed( onlineInfo.getFailed() );

        return onlineInfoDto;
    }

    protected ActiveServiceDto activeServiceToActiveServiceDto(ActiveService activeService) {
        if ( activeService == null ) {
            return null;
        }

        ActiveServiceDto activeServiceDto = new ActiveServiceDto();

        activeServiceDto.setBaseTraffic( activeService.getBaseTraffic() );
        activeServiceDto.setServiceType( activeService.getServiceType() );
        activeServiceDto.setPaymentType( activeService.getPaymentType() );
        activeServiceDto.setOrderNumber( activeService.getOrderNumber() );
        activeServiceDto.setOrderDate( activeService.getOrderDate() );
        activeServiceDto.setActivationDate( activeService.getActivationDate() );

        return activeServiceDto;
    }

    protected TimeCreditDto timeCreditToTimeCreditDto(TimeCredit timeCredit) {
        if ( timeCredit == null ) {
            return null;
        }

        TimeCreditDto timeCreditDto = new TimeCreditDto();

        timeCreditDto.setCreditStatus( timeCredit.getCreditStatus() );
        timeCreditDto.setRemainCredit( timeCredit.getRemainCredit() );

        return timeCreditDto;
    }
}
