package br.com.Portifolio.Bank.system.controller;

import br.com.Portifolio.Bank.system.dto.LoanDTO;
import br.com.Portifolio.Bank.system.model.Loan;
import br.com.Portifolio.Bank.system.service.LoanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bank")
public class LoanController {

    @Autowired
    private LoanService service;

    @PostMapping("/create/loan/{numberAccount}")
    public ResponseEntity<Loan> createLoan(@RequestBody LoanDTO dto, @PathVariable Integer numberAccount){
        service.createLoan(dto,numberAccount);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/loan/pay/{numberAccount}/{installment}")
    public ResponseEntity<Loan> payLoan(@PathVariable Integer numberAccount, @PathVariable Integer installment,
                                        @RequestBody Double value){
        service.payLoan(numberAccount,installment,value);
        return ResponseEntity.ok().build();
    }

}
