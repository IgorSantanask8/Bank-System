package br.com.Portifolio.Bank.system.repository;

import br.com.Portifolio.Bank.system.model.Account;
import br.com.Portifolio.Bank.system.model.Custommer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Long> {

    Optional<Account> findByAccountNumber(Integer accountNumber);

    boolean existsByCustommer(Custommer custommer);

    boolean existsByAccountNumber(Integer numberAccount);

    Account getReferenceByAccountNumber(Integer numberAccount);

    boolean existsByLoan(Account account);
}
