package br.com.Portifolio.Bank.system.service;

import br.com.Portifolio.Bank.system.exception.AccountException;
import br.com.Portifolio.Bank.system.model.Account;
import br.com.Portifolio.Bank.system.model.Custommer;
import br.com.Portifolio.Bank.system.repository.AccountRepository;
import br.com.Portifolio.Bank.system.repository.CustommerRepository;
import br.com.Portifolio.Bank.system.repository.TransactionRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AccountServiceTest {

    @Mock
    private CustommerRepository custommerRepository;
    @Mock
    private AccountRepository accountRepository; //Create a fake version of AccountRepository
    @Mock
    private TransactionRepository transactionRepository;
    @InjectMocks
    private AccountService accountService;//Inject the fake repository to the service
    @Captor
    private ArgumentCaptor<Account> argumentCaptor;

    @Test
    @DisplayName("Return Credit = 500")
    void cenario01(){
        //configuration. When the income is < 2000
        //ARRANGE
        Integer numberAccount = 1234;
        Custommer custommer = new Custommer();
        custommer.setIncome(1000.0);

        Account account = new Account();
        account.setCustommer(custommer);

        when(accountRepository.getReferenceByAccountNumber(numberAccount)).thenReturn(account);

        //ACT
        accountService.credit(numberAccount);

        //ASSERT
        Assertions.assertEquals(500,account.getCredit().getValue());
        Assertions.assertEquals(3.0,account.getCredit().getReview());

        verify(accountRepository).save(account);
    }

    @Test
    @DisplayName("Return Credit = 3000")
    void cenario02(){
        //Configuration. When the income is > 2000 and < 6000
        //ARRANGE
        Integer numberAccount = 1234;
        Custommer custommer = new Custommer();
        custommer.setIncome(3000.0);

        Account account = new Account();
        account.setCustommer(custommer);

        when(accountRepository.getReferenceByAccountNumber(numberAccount)).thenReturn(account);

        //ACT
        accountService.credit(numberAccount);

        //ASSERT
        Assertions.assertEquals(3000.0,account.getCredit().getValue());
        Assertions.assertEquals(6.0,account.getCredit().getReview());

        verify(accountRepository).save(account);
    }

    @Test
    @DisplayName("Return credit = 100000")
    void cenario03(){
        //Configuration. When the income is > 6000
        //ARRANGE
        Integer numberAccount = 1234;
        Custommer custommer = new Custommer();
        custommer.setIncome(7000.0);

        Account account = new Account();
        account.setCustommer(custommer);

        when(accountRepository.getReferenceByAccountNumber(numberAccount)).thenReturn(account);

        //ACT
        accountService.credit(numberAccount);

        //ASSERT
        Assertions.assertEquals(10000.0,account.getCredit().getValue());
        Assertions.assertEquals(8.0,account.getCredit().getReview());

        verify(accountRepository).save(account);
    }

    @Test
    @DisplayName("VerifyWithdrawNotFoundAccount")
    void cenario04(){
        Integer numberAccount = 1234;
        Custommer custommer = new Custommer();

        Account account = new Account();
        account.setCustommer(custommer);

        BDDMockito.given(accountRepository.findByAccountNumber(numberAccount)).willReturn(Optional.empty());


        Assertions.assertThrows(AccountException.class,() -> accountService.withdraw(numberAccount, 600.0));
    }

    @Test
    @DisplayName("VerifyWithdrawFoundAccount")
    void cenario05(){
        Integer numberAccount = 1234;
        Custommer custommer = new Custommer();

        Account account = new Account();
        account.setBalance(600.0);
        account.setCustommer(custommer);

        BDDMockito.given(accountRepository.findByAccountNumber(numberAccount)).willReturn(Optional.of(account));


        Assertions.assertDoesNotThrow(() -> accountService.withdraw(numberAccount, 500.0));
    }
    @Test
    @DisplayName("Create account when cpf exists")
    void cenario06(){
        String cpf = "12345678910";
        Custommer custommer = new Custommer();
        custommer.setCpf(cpf);

        Account account = new Account();

        BDDMockito.given(custommerRepository.findByCpf(cpf)).willReturn(Optional.empty());

        Assertions.assertThrows(AccountException.class,() -> accountService.createAccount(account,cpf));
    }

    @Test
    @DisplayName("Create account when cpf exists")
    void cenario07(){
        String cpf = "12345678910";
        Custommer custommer = new Custommer();
        custommer.setCpf(cpf);

        Account account = new Account();

        BDDMockito.given(custommerRepository.findByCpf(cpf)).willReturn(Optional.of(custommer));

        Assertions.assertDoesNotThrow(() -> accountService.createAccount(account,cpf));
    }

}