package com.ghost4hat.anon_4hat.controller.handle;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.ghost4hat.anon_4hat.errors.DataAlreadyExistsException;
import com.ghost4hat.anon_4hat.errors.DataNotFoundException;

@ControllerAdvice
public class GlobalHandler {
    private final String ERROR = "error";
    
    @ExceptionHandler(DataAlreadyExistsException.class)
    public ResponseEntity<Map<String,String>> handleExists(DataAlreadyExistsException dataAlreadyExistsException) {
        return new ResponseEntity<>(Map.of(ERROR, dataAlreadyExistsException.getMessage()), HttpStatus.CONFLICT);
    }

    @ExceptionHandler(DataNotFoundException.class)
    public ResponseEntity<Map<String,String>> handleExists(DataNotFoundException dataNotFoundException) {
        return new ResponseEntity<>(Map.of(ERROR, dataNotFoundException.getMessage()), HttpStatus.NOT_FOUND);
    }
}
