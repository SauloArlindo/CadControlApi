package com.saulo.cadcontrol.infra;

import org.springframework.http.HttpStatus;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor 
@Setter 
@Getter 
public class RestErrorMessage {
    private HttpStatus httpStatus;
    private String message;
}
