package com.corelate.orchestrator.exeption;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.BAD_REQUEST)
public class TemplateAlreadyExistsException extends RuntimeException {

    public TemplateAlreadyExistsException(String message){
        super(message);
    }
}
