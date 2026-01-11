package br.com.Portifolio.Bank.system.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public enum AccountType {

    @JsonProperty("current")
    CURRENT_ACCOUNT,
    @JsonProperty("savings")
    SAVINGS_ACCOUNT
}
