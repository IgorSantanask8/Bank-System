package br.com.Portifolio.Bank.system.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CustommerException.class)
    public ResponseEntity<ResponseError> custommerException(CustommerException e){

        ResponseError error =new ResponseError(
                e.getMessage(),
                HttpStatus.BAD_REQUEST,
                LocalDateTime.now()
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    @ExceptionHandler(AdressException.class)
    public ResponseEntity<ResponseError> AdressException(AdressException ex){

            ResponseError error = new ResponseError(
                    ex.getMessage(),
                    HttpStatus.BAD_REQUEST,
                    LocalDateTime.now()
            );

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    @ExceptionHandler(AccountException.class)
    public ResponseEntity<ResponseError> AccountException(AccountException ex){

        ResponseError error = new ResponseError(
                ex.getMessage(),
                HttpStatus.BAD_REQUEST,
                LocalDateTime.now()
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

}

