package com.bluebank.wallet_api.controller;

import com.bluebank.wallet_api.dto.TransactionDTO;
import com.bluebank.wallet_api.dto.TransactionResponseDTO;
import com.bluebank.wallet_api.model.Transaction;
import com.bluebank.wallet_api.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @PostMapping
    public ResponseEntity<TransactionResponseDTO> createTransaction(@RequestBody  @Valid TransactionDTO transaction) throws Exception {
        Transaction newTransaction = this.transactionService.createTransaction(transaction);

        TransactionResponseDTO response = new TransactionResponseDTO(
                newTransaction.getId(),
                newTransaction.getAmount(),
                newTransaction.getPayer().getFirstName() + " " + newTransaction.getPayer().getLastName(),
                 newTransaction.getPayee().getFirstName() + " " + newTransaction.getPayee().getLastName(),
                  newTransaction.getTimestamp()
                );

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

}
