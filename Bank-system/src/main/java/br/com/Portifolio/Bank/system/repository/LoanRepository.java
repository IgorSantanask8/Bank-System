package br.com.Portifolio.Bank.system.repository;

import br.com.Portifolio.Bank.system.model.Account;
import br.com.Portifolio.Bank.system.model.Loan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanRepository extends JpaRepository<Loan,Long> {
    void deleteByAccount(Account account);

    boolean existsByAccount(Account account);
}
