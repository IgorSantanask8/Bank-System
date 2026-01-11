package br.com.Portifolio.Bank.system.repository;

import br.com.Portifolio.Bank.system.model.Account;
import br.com.Portifolio.Bank.system.model.Transactions;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transactions, Long> {

    boolean existsByAccount(Account account);
}
