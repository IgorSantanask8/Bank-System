package br.com.Portifolio.Bank.system.service;

import br.com.Portifolio.Bank.system.dto.CustommerDTO;
import br.com.Portifolio.Bank.system.exception.CustommerException;
import br.com.Portifolio.Bank.system.model.Custommer;
import br.com.Portifolio.Bank.system.repository.AdressRepository;
import br.com.Portifolio.Bank.system.repository.CustommerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CustommerService {

    @Autowired
    private CustommerRepository repository;
    @Autowired
    private AdressRepository adressRepository;

    public List<CustommerDTO> convert(List<Custommer> custommers) {
        return custommers.stream()
                .map(c -> new CustommerDTO(c.getName(), c.getCpf(), c.getAge(), c.getDateofBirth()
                        , c.getAdress(),c.getIncome()))
                .collect(Collectors.toList());
    }


    public Custommer createCustommer(Custommer custommer) {
        Optional<Custommer> newCustommer = repository.findByCpf(custommer.getCpf());

        if (newCustommer.isPresent()) {
            throw new CustommerException("Client already registered");
        }
        return repository.save(custommer);
    }


    public List<CustommerDTO> obtainAllCustommers() {
        return convert(repository.findAll());
    }

    public void delete(String cpf) {
        if(!repository.existsByCpf(cpf)){
            throw new CustommerException("Customer not found");
        }
        Custommer custommerDelete = repository.getReferenceByCpf(cpf);
        repository.delete(custommerDelete);
    }

    public Optional<Custommer> obtainCostummer(String cpf) {
        Optional<Custommer> custommer = repository.findByCpf(cpf);

        custommer.ifPresent(c -> System.out.println("Client found"));

        return custommer;
    }

}
