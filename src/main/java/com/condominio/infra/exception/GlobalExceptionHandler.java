package com.condominio.infra.exception;

import com.condominio.dto.ErrorResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RegraDeNegocioException.class)
    public ResponseEntity<ErrorResponseDTO> handleRegraDeNegocio(RegraDeNegocioException ex) {

        HttpStatus status = HttpStatus.BAD_REQUEST;

        if (ex.getCode().contains("DUPLICADO") || ex.getCode().contains("OCUPADO")) {
            status = HttpStatus.CONFLICT;
        }

        return ResponseEntity.status(status).body(new ErrorResponseDTO(
                ex.getCode(),
                ex.getMessage(),
                ex.getField()
        ));
    }


    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseDTO> handleValidation(MethodArgumentNotValidException ex) {
        var erro = ex.getFieldErrors().get(0); // Pega o primeiro erro
        return ResponseEntity.badRequest().body(new ErrorResponseDTO(
                "DADOS_INVALIDOS",
                erro.getDefaultMessage(),
                erro.getField()
        ));
    }
}