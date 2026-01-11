package br.com.Portifolio.Bank.system.controller;

import br.com.Portifolio.Bank.system.dto.CustommerDTO;
import br.com.Portifolio.Bank.system.model.Adress;
import br.com.Portifolio.Bank.system.model.Custommer;
import br.com.Portifolio.Bank.system.service.CustommerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/bank")
public class CustommerController {

    @Autowired
    private CustommerService service;

    @PostMapping("/create/custommer")
    public Custommer createCustommer(@RequestBody Custommer custommer){
       return service.createCustommer(custommer);
    }

    @GetMapping("/client")
    public List<CustommerDTO> obtainAllCustommers(){
        return service.obtainAllCustommers();
    }

    @GetMapping("/client/get/{cpf}")
    public ResponseEntity<Custommer> obtainCostummer(@PathVariable String cpf){
         return service.obtainCostummer(cpf)
                 .map(ResponseEntity::ok)
                 .orElse(ResponseEntity.notFound().build());

    }

    @DeleteMapping("/client/delete/{cpf}")
    public ResponseEntity<Custommer> delete(@PathVariable String cpf){
        service.delete(cpf);
        return ResponseEntity.noContent().build();
    }

}
