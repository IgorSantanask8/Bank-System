package br.com.Portifolio.Bank.system.service;

import br.com.Portifolio.Bank.system.dto.LoanDTO;
import br.com.Portifolio.Bank.system.exception.AccountException;
import br.com.Portifolio.Bank.system.model.Account;
import br.com.Portifolio.Bank.system.model.Loan;
import br.com.Portifolio.Bank.system.model.LoanStatus;
import br.com.Portifolio.Bank.system.repository.AccountRepository;
import br.com.Portifolio.Bank.system.repository.LoanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class LoanService {

    @Autowired
    private LoanRepository repository;
    @Autowired
    private AccountRepository accountRepository;


    public void createLoan(LoanDTO dto, Integer numberAccount) {
        Optional<Account> accountOptional = accountRepository.findByAccountNumber(numberAccount);

        if(!accountOptional.isPresent()){
            throw new AccountException("Account not found");
        }
        Loan loan = new Loan();
        loan.setValue(dto.value());
        loan.setInstallments(dto.installments());
        loan.setStatus(LoanStatus.UNPAID);
        loan.setDate(dto.date().now());

        Account account = accountOptional.get();
        loan.setAccount(account);

        account.setLoan(loan);

        repository.save(loan);

    }

    public void payLoan(Integer numberAccount, Integer installment, Double value) {
        Optional<Account> optionalAccount = accountRepository.findByAccountNumber(numberAccount);

        if(!optionalAccount.isPresent()){
            throw new AccountException("Account not found");
        }
        Account account = optionalAccount.get();
        if(!repository.existsByAccount(account)){
            throw new AccountException("This account does not have a active loan");
        }
        Loan loan = account.getLoan();

        if(account.getBalance() > value){

            account.setBalance(account.getBalance() - value);
            loan.setInstallments(loan.getInstallments() - 1);
            loan.setValue(loan.getValue() - value);

        }else if(account.getBalance() < value){
            throw new AccountException("You don't have this money");
        }

        if(loan.getInstallments() == 0){
            loan.setStatus(LoanStatus.PAID);
        }
        repository.save(loan);
    }
}
