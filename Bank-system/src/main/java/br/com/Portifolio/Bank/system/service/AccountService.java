package br.com.Portifolio.Bank.system.service;

import br.com.Portifolio.Bank.system.dto.AccountDTO;
import br.com.Portifolio.Bank.system.exception.AccountException;
import br.com.Portifolio.Bank.system.model.*;
import br.com.Portifolio.Bank.system.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AccountService {

    @Autowired
    private AccountRepository repository;
    @Autowired
    private TransactionRepository transactionRepository;
    @Autowired
    private CustommerRepository custommerRepository;
    @Autowired
    private CreditRepository creditRepository;
    @Autowired
    private LoanRepository loanRepository;

    private ObjectMapper mapper = new ObjectMapper();
    private List<Transactions> transactionsList = new ArrayList<>();
    private Transactions transactions = new Transactions();


    public Optional<Account> withdraw(Integer accountNumber, Double value) {
        Optional<Account> accountAction = repository.findByAccountNumber(accountNumber);

        if(!accountAction.isPresent()){
            throw new AccountException("Account not found");
        }
            Account account = accountAction.get();
            if(account.getBalance() < value || account.getBalance() < 0){
                throw new AccountException("Error, insuficient balance");
            }
            account.setBalance(account.getBalance() - value);
            repository.save(account);

        transactions.setType(TransactionType.WITHDRAW);
        transactions.setDate(LocalDateTime.now());
        transactions.setAccount(account);
        transactionRepository.save(transactions);

        return accountAction;
    }



    public Account createAccount(Account account, String clientCpf) {
        Optional<Custommer> c = custommerRepository.findByCpf(clientCpf);

        if(!c.isPresent()){
            throw new AccountException("The client does not exist");
        }
        Custommer custommer = c.get();
        boolean hasAccount = repository.existsByCustommer(custommer);

        if(hasAccount){
            throw new AccountException("This client already has an account");
        }
        account.setCustommer(custommer);
        return repository.save(account);
    }


    public List<AccountDTO> convert(List<Account> accountList){
        return accountList.stream()
                .map(a -> new AccountDTO(a.getType(),a.getAccountNumber(),a.getAgency(),a.getBalance(),a.getCredit(),a.getLoan()))
                .collect(Collectors.toList());
    }


    public List<AccountDTO> obtainAllAccounts() {
        return convert(repository.findAll());
    }

    public Optional<Account> deposit(Integer accountNumber, Double value) {
        Optional<Account> accountAction = repository.findByAccountNumber(accountNumber);

        if(!accountAction.isPresent()){
            throw new AccountException("Account not found");
        }
            Account account = accountAction.get();
            account.setBalance(account.getBalance() + value);
            System.out.println("Operation done");
            repository.save(account);

        transactions.setDate(LocalDateTime.now());
        transactions.setAccount(account);
        transactions.setType(TransactionType.DEPOSIT);
        transactionRepository.save(transactions);

        return accountAction;
    }


    public void tranfer(Integer idOrigin, Integer idDestination, Double value) {
        Optional<Account> accountOrigin = repository.findByAccountNumber(idOrigin);
        Optional<Account> accountDestination = repository.findByAccountNumber(idDestination);

        if(!accountOrigin.isPresent() || !accountDestination.isPresent()){
            throw new AccountException("Error, Accounts not found");
        }
        Account account_1 = accountOrigin.get();
        Account account_2 = accountDestination.get();

        if(account_1.getBalance() < value){
            throw new AccountException("Insuficient balance");
        }
        account_1.setBalance(account_1.getBalance() - value);
        account_2.setBalance(account_2.getBalance() + value);

        Transactions transactions = new Transactions();
        transactions.setType(TransactionType.TRANSFER);
        transactions.setDate(LocalDateTime.now());
        transactions.setAccount(account_1);

        repository.save(account_1);
        repository.save(account_2);
    }

    public void delete(Integer numberAccount) {
        if(!repository.existsByAccountNumber(numberAccount)){
            throw new AccountException("Account not found");
        }
        Account accountDelete = repository.getReferenceByAccountNumber(numberAccount);


        repository.delete(accountDelete);
    }

    public void credit(Integer numberAccount) {
        Account account = repository.getReferenceByAccountNumber(numberAccount);
        Custommer custommer = account.getCustommer();
        Credit credit = new Credit();

        if(custommer.getIncome() <=2000){
            credit.setValue(500.0);
            credit.setReview(3.0);
            credit.setCustommer(custommer);
            account.setCredit(credit);
        }else if(custommer.getIncome() >= 2000 && custommer.getIncome() <= 6000){
            credit.setValue(3000.0);
            credit.setReview(6.0);
            credit.setCustommer(custommer);
            account.setCredit(credit);
        }else if(custommer.getIncome() >= 6000){
            credit.setValue(10000.0);
            credit.setReview(8.0);
            credit.setCustommer(custommer);
            account.setCredit(credit);
        }
        repository.save(account);
    }

    public Optional<Account> findAccount(Integer numberAccount) {
        Optional<Account> a = repository.findByAccountNumber(numberAccount);

        a.ifPresent(c -> System.out.println("Account find"));
        return a;
    }
}
