package br.com.Portifolio.Bank.system.dto;

import br.com.Portifolio.Bank.system.model.Account;
import br.com.Portifolio.Bank.system.model.TransactionType;

import java.time.LocalDateTime;

public record TransactionDTO (TransactionType type,
                              Integer account,
                              LocalDateTime date){
}
