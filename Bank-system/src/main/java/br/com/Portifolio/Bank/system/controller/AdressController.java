package br.com.Portifolio.Bank.system.controller;

import br.com.Portifolio.Bank.system.model.Adress;
import br.com.Portifolio.Bank.system.model.Custommer;
import br.com.Portifolio.Bank.system.service.AdressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bank")
public class AdressController {

    @Autowired
    private AdressService service;

    @PutMapping("/client/add/adress/{cpf}")
    public ResponseEntity<Custommer> addAdress(@RequestBody Adress adress, @PathVariable String cpf ){
        service.addAdress(adress, cpf);
        return ResponseEntity.ok().build();
    }
}
