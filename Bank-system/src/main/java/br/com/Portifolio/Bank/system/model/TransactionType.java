package br.com.Portifolio.Bank.system.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public enum TransactionType {

    @JsonProperty("withdraw")
    WITHDRAW,
    @JsonProperty("deposit")
    DEPOSIT,
    @JsonProperty("transfer")
    TRANSFER
}
