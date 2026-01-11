package br.com.Portifolio.Bank.system.controller;

import br.com.Portifolio.Bank.system.dto.TransactionDTO;
import br.com.Portifolio.Bank.system.model.Transactions;
import br.com.Portifolio.Bank.system.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/bank")
public class TransactionController {

    @Autowired
    private TransactionService service;

    @GetMapping("/transactions")
    public List<TransactionDTO> obtainAllTransactions(){
        return service.obtainAllTransactions();
    }

    @GetMapping("/transactions/{numberAccount}")
    public ResponseEntity<Transactions> obtainTByNumber(@PathVariable Integer numberAccount){
        service.obtainTByNumber(numberAccount);
        return ResponseEntity.ok().build();
    }
}
