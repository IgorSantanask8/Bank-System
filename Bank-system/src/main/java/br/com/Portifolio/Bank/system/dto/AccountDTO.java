package br.com.Portifolio.Bank.system.dto;

import br.com.Portifolio.Bank.system.model.AccountType;
import br.com.Portifolio.Bank.system.model.Credit;
import br.com.Portifolio.Bank.system.model.Loan;
import org.antlr.v4.runtime.misc.NotNull;

public record AccountDTO(@NotNull AccountType type,
                         @NotNull Integer accountNumber,
                         @NotNull Integer agency,
                         @NotNull Double balance,
                         Credit credit,
                         Loan loan) {
}
