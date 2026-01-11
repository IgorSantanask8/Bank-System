package br.com.Portifolio.Bank.system.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public enum LoanStatus {
    @JsonProperty("paid")
    PAID,
    @JsonProperty("unpaid")
    UNPAID
}
