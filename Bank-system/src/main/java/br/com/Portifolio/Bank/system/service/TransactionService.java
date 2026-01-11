package br.com.Portifolio.Bank.system.service;

import br.com.Portifolio.Bank.system.dto.TransactionDTO;
import br.com.Portifolio.Bank.system.model.Account;
import br.com.Portifolio.Bank.system.model.Transactions;
import br.com.Portifolio.Bank.system.repository.AccountRepository;
import br.com.Portifolio.Bank.system.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;
    @Autowired
    private AccountRepository repository;

    public List<TransactionDTO> convert(List<Transactions> transactions){
        return transactions.stream()
                .map(t -> new TransactionDTO(t.getType(),t.getAccount().getAccountNumber(),t.getDate()))
                .collect(Collectors.toList());
    }


    public List<TransactionDTO> obtainAllTransactions() {
        return convert(transactionRepository.findAll());
    }

    public List<Transactions> obtainTByNumber(Integer numberAccount) {
        Account account = repository.getReferenceByAccountNumber(numberAccount);
        return account.getTransactionsList();
    }
}
