package br.com.Portifolio.Bank.system.repository;

import br.com.Portifolio.Bank.system.model.Credit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CreditRepository extends JpaRepository<Credit, Long> {
}
