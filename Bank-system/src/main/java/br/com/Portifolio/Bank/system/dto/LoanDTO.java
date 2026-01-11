package br.com.Portifolio.Bank.system.dto;

import br.com.Portifolio.Bank.system.model.LoanStatus;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record LoanDTO(
        @NotNull Double value,
        @NotNull Integer installments,
        @NotNull LoanStatus status,
        @NotNull LocalDate date
) {
}
