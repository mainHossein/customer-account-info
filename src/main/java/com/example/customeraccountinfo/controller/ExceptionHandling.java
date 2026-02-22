package com.example.customeraccountinfo.controller;

import com.example.customeraccountinfo.domain.entity.Data;
import com.example.customeraccountinfo.domain.entity.RequestLog;
import com.example.customeraccountinfo.domain.entity.Result;
import com.example.customeraccountinfo.domain.entity.Status;
import com.example.customeraccountinfo.repository.RequestLogRepository;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

@RestControllerAdvice
public class ExceptionHandling {

    private final RequestLogRepository requestLogRepository;

    public ExceptionHandling(RequestLogRepository requestLogRepository) {
        this.requestLogRepository = requestLogRepository;
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Result> badRequest(MethodArgumentTypeMismatchException exception,
                                                  HttpServletRequest request) {
        String message = "tellNumber should be numeric";
        Status status = new Status(400, message);
        Data data = new Data();
        Result result = new Result();
        RequestLog requestLog = new RequestLog(String.valueOf(exception.getValue()), request.getRemoteAddr(), status);
        RequestLog savedRequestLog = requestLogRepository.save(requestLog);
        data.setInformation(null);
        data.setStatus(status);
        result.setData(data);
        result.getData().setRequestId(savedRequestLog.getRequestId());
        return new ResponseEntity<>(result, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<Result> notFound(NoResourceFoundException exception,
                                                  HttpServletRequest request) {
        String message = "this URI is not valid";
        Status status = new Status(404, message);
        Data data = new Data();
        Result result = new Result();
        RequestLog requestLog = new RequestLog(exception.getResourcePath(), request.getRemoteAddr(), status);
        RequestLog savedRequestLog = requestLogRepository.save(requestLog);
        data.setInformation(null);
        data.setStatus(status);
        result.setData(data);
        result.getData().setRequestId(savedRequestLog.getRequestId());
        return new ResponseEntity<>(result, HttpStatus.NOT_FOUND);
    }
}
