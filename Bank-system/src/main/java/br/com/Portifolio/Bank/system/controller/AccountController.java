package br.com.Portifolio.Bank.system.controller;

import br.com.Portifolio.Bank.system.dto.AccountDTO;
import br.com.Portifolio.Bank.system.model.Account;
import br.com.Portifolio.Bank.system.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/bank")
public class AccountController {

    @Autowired
    private AccountService service;

    @PostMapping("/create/account/{clientCpf}")
    public Account createAccount(@RequestBody @Valid Account account, @PathVariable String clientCpf){
        return service.createAccount(account,clientCpf);
    }

    @PutMapping("/client/withdraw/{accountNumber}")
    public ResponseEntity<Account> withdraw(@PathVariable Integer accountNumber
            , @RequestBody Double value){
        service.withdraw(accountNumber, value);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/client/deposit/{accountNumber}")
    public ResponseEntity<Account> deposit(@PathVariable Integer accountNumber,
                                           @RequestBody Double value){
        service.deposit(accountNumber,value);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/accounts")
    public List<AccountDTO> obtainAllAccounts(){
        return service.obtainAllAccounts();
    }

    @GetMapping("/accounts/{numberAccount}")
    public ResponseEntity<Account> findAccount(@PathVariable Integer numberAccount){
        return service.findAccount(numberAccount)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/account/transfer/{idOrigin}/{idDestination}")
    public ResponseEntity<Account> transfer(@PathVariable Integer idOrigin, @PathVariable Integer idDestination,
                                            @RequestBody Double value){
        service.tranfer(idOrigin,idDestination,value);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/account/delete/{numberAccount}")
    public ResponseEntity<Account> delele(@PathVariable Integer numberAccount){
        service.delete(numberAccount);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/account/{numberAccount}/credit")
    public ResponseEntity<Account> credit(@PathVariable Integer numberAccount){
        service.credit(numberAccount);
        return ResponseEntity.ok().build();
    }
}
