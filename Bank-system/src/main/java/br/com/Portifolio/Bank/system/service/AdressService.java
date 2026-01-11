package br.com.Portifolio.Bank.system.service;

import br.com.Portifolio.Bank.system.dto.AdressDTO;
import br.com.Portifolio.Bank.system.model.Adress;
import br.com.Portifolio.Bank.system.model.Custommer;
import br.com.Portifolio.Bank.system.repository.AdressRepository;
import br.com.Portifolio.Bank.system.repository.CustommerRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AdressService {

    @Autowired
    private AdressRepository repository;
    @Autowired
    private CustommerRepository custommerRepository;

    @Transactional
    public void addAdress(Adress adress, String cpf) {
        Optional<Custommer> c = custommerRepository.findByCpf(cpf);

        Custommer custommer = c.get();

        repository.save(adress);

        custommer.setAdress(adress);

        custommerRepository.save(custommer);
    }

    public List<AdressDTO> convert(List<Adress> adress){
        return adress.stream()
                .map(a -> new AdressDTO(a.getCity(),a.getNeighborhood(),a.getState(),
                        a.getAvenue(),a.getNumber()))
                .collect(Collectors.toList());
    }
}
