package com.bluebank.wallet_api.infra;

import com.bluebank.wallet_api.dto.ExceptionDTO;
import jdk.management.jfr.RemoteRecordingStream;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice
public class RestExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionDTO> handleGeneralException(Exception exception) {
       ExceptionDTO response = new ExceptionDTO(exception.getMessage(), "500");
       return ResponseEntity.internalServerError().body(response);
    }

}
