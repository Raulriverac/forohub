package com.aluracursos.forohub.domain.topico;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class TratadorDeErrores {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> tratarError(RuntimeException ex){
        return ResponseEntity.badRequest().body(ex.getMessage());
    }

}
