package br.com.Portifolio.Bank.system.controller;

import br.com.Portifolio.Bank.system.model.Custommer;
import br.com.Portifolio.Bank.system.service.AccountService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

@SpringBootTest
@AutoConfigureMockMvc
class AccountControllerTest {

    @Autowired
    private MockMvc mvc;

    @MockitoBean
    private AccountService service;


    @Test
    @DisplayName("Should return 400 when trying to create account when JSON is empty")
    void scenario01() throws Exception {
        //ARRANGE
        String json = "{}";
        String cpfExample = "12345678910";

        Mockito.when(service.createAccount(Mockito.any(),Mockito.anyString()))
                .thenThrow(new org.springframework.web.server.ResponseStatusException(HttpStatus.BAD_REQUEST));

        //ACT
        var response = mvc.perform(
                post("/bank/create/account/{clienteCpf}",cpfExample)
                        .content(json)
                        .contentType(MediaType.APPLICATION_JSON)
        ).andReturn().getResponse();

        //ASSERT
        Assertions.assertEquals(400,response.getStatus());
    }

    @Test
    @DisplayName("Should return 200 when trying to create account")
    void scenario02() throws Exception {
        //ARRANGE
        String cpfExample = "12345678910";
        Custommer custommer = new Custommer();
        custommer.setCpf(cpfExample);
        String json = """
                {
                        "type": "current",
                        "accountNumber": 456753,
                        "agency": 7,
                        "balance": 6000,
                        "credit": null
                }
                """;

        //ACT
        var response = mvc.perform(
                post("/bank/create/account/{clienteCpf}",cpfExample)
                        .content(json)
                        .contentType(MediaType.APPLICATION_JSON)
        ).andReturn().getResponse();

        //ASSERT
        Assertions.assertEquals(200,response.getStatus());
    }

}