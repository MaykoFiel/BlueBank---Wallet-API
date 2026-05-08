package com.bluebank.wallet_api.service;

import com.bluebank.wallet_api.dto.TransactionDTO;
import com.bluebank.wallet_api.model.Transaction;
import com.bluebank.wallet_api.model.User;
import com.bluebank.wallet_api.repository.TransactionRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class TransactionService {

    @Autowired
    private  UserService userService;

    @Autowired
    private TransactionRepository repository;

    @Transactional
    public Transaction createTransaction(TransactionDTO transaction) throws Exception {
        User payer = this.userService.findUserById(transaction.payerId());
        User payee = this.userService.findUserById(transaction.payeeId());

        this.userService.validateTransaction(payer, transaction.value());

        payer.setBalance(payer.getBalance().subtract(transaction.value()));
        payee.setBalance(payee.getBalance().add(transaction.value()));


        Transaction newTransaction = new Transaction();
        newTransaction.setAmount(transaction.value());
        newTransaction.setPayer(payer);
        newTransaction.setPayee(payee);
        newTransaction.setTimestamp(LocalDateTime.now());

        this.repository.save(newTransaction);
        this.repository.flush();

        return newTransaction;
    }

}
