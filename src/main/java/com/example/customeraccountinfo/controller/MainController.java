package com.example.customeraccountinfo.controller;

import com.example.customeraccountinfo.domain.entity.Data;
import com.example.customeraccountinfo.domain.entity.RequestLog;
import com.example.customeraccountinfo.domain.entity.Result;
import com.example.customeraccountinfo.domain.entity.Status;
import com.example.customeraccountinfo.domain.model.InformationDto;
import com.example.customeraccountinfo.repository.RequestLogRepository;
import com.example.customeraccountinfo.service.InformationService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class MainController {

    private final InformationService informationService;
    private final RequestLogRepository requestLogRepository;

    public MainController(InformationService informationService, RequestLogRepository requestLogRepository) {
        this.informationService = informationService;
        this.requestLogRepository = requestLogRepository;
    }

    @GetMapping("customeraccinfo/{tellNumber}")
    public ResponseEntity<Result> getAccountInfo(@PathVariable Long tellNumber, HttpServletRequest request) throws Exception {
        Result result = new Result();
        Data data = new Data();
        Status status = new Status();
        RequestLog requestLog;
        InformationDto fetchedAccount = informationService.getByNumber(tellNumber);
        ResponseEntity<Result> responseEntity;
        if (fetchedAccount != null) {
            status.setCode(202);
            status.setMessage("Accepted !");
            requestLog = new RequestLog(String.valueOf(tellNumber), request.getRemoteAddr(), status);
            RequestLog savedRequestLog = requestLogRepository.save(requestLog);
            data.setInformation(fetchedAccount);
            data.setStatus(status);
            result.setData(data);
            result.getData().setRequestId(savedRequestLog.getRequestId());
            responseEntity = new ResponseEntity<>(result, HttpStatus.ACCEPTED);
        } else {
            status.setCode(422);
            status.setMessage("Unprocessable Entity!");
            requestLog = new RequestLog(String.valueOf(tellNumber), request.getRemoteAddr(), status);
            RequestLog savedRequestLog = requestLogRepository.save(requestLog);
            data.setInformation(null);
            data.setStatus(status);
            result.setData(data);
            result.getData().setRequestId(savedRequestLog.getRequestId());
            responseEntity = new ResponseEntity<>(result, HttpStatus.UNPROCESSABLE_ENTITY);
        }
        return responseEntity;
    }

}
