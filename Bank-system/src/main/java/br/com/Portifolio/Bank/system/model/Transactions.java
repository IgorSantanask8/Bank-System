package br.com.Portifolio.Bank.system.model;

import jakarta.persistence.*;


import java.time.LocalDateTime;

@Entity
@Table(name = "transaction")
public class Transactions {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated
    private TransactionType type;

    @ManyToOne(cascade = CascadeType.ALL,fetch = FetchType.EAGER)
    private Account account;

    private LocalDateTime date;

    public Transactions(){}

    public Transactions(TransactionType type, Account account, LocalDateTime date) {
        this.type = type;
        this.account = account;
        this.date = date;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TransactionType getType() {
        return type;
    }

    public void setType(TransactionType type) {
        this.type = type;
    }

    public Account getAccount() {
        return account;
    }

    public void setAccount(Account account) {
        this.account = account;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }
}
