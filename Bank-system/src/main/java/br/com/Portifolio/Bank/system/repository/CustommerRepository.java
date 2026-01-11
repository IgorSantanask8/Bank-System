package br.com.Portifolio.Bank.system.repository;

import br.com.Portifolio.Bank.system.model.Adress;
import br.com.Portifolio.Bank.system.model.Custommer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface CustommerRepository extends JpaRepository<Custommer, Long> {

    Optional<Custommer> findByCpf(String cpf);

    @Query("SELECT COUNT(c) FROM Custommer c WHERE c.cpf = :cpf")
    Long check(@Param("cpf") String cpf);

    Custommer getReferenceByCpf(String cpf);

    boolean existsByCpf(String cpf);

    boolean existsByAdress(Adress adress);
}

