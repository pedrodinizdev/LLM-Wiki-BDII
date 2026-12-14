package com.BearShelf.projeto.config;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class TratadorDeErros {

    // Duas requisições simultâneas passam no "exists" e o banco barra a segunda
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<String> conflito(DataIntegrityViolationException erro) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body("Conflito: o registro já existe ou viola uma restrição do banco");
    }

    @ExceptionHandler(ObjectOptimisticLockingFailureException.class)
    public ResponseEntity<String> conflitoDeVersao(ObjectOptimisticLockingFailureException erro) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body("Conflito: o registro foi alterado por outra operação. Atualize os dados e tente novamente");
    }
}