package br.com.Portifolio.Bank.system.dto;

import br.com.Portifolio.Bank.system.model.Adress;

import java.time.LocalDate;

public record CustommerDTO(String name,
                           String cpf,
                           Integer age,
                           LocalDate dateofBirth,
                           Adress adress,
                           Double income) {
}
