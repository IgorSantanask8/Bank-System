package br.com.Portifolio.Bank.system.exception;

import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

public record ResponseError(String mensagem, HttpStatus httpStatus, LocalDateTime now) {
}
