package com.bluebank.wallet_api.service;

import com.bluebank.wallet_api.dto.UserDTO;
import com.bluebank.wallet_api.exception.InsufficientBalanceException;
import com.bluebank.wallet_api.exception.UnauthorizedTransactionException;
import com.bluebank.wallet_api.model.Transaction;
import com.bluebank.wallet_api.model.User;
import com.bluebank.wallet_api.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.bluebank.wallet_api.enums.UserType;
import java.math.BigDecimal;
import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository repository;

    public void validateTransaction(User payer, BigDecimal amount)  {

        if (payer.getUserType() == UserType.MERCHANT) {
            throw new UnauthorizedTransactionException("Logista nã podem realizar transferências, apenas receber.");
        }

        if (payer.getBalance().compareTo(amount) < 0) {
            throw new InsufficientBalanceException("Saldo insuficiente.");
        }
    }

    public User findUserById(Long id) throws Exception {
       return this.repository.findById(id).orElseThrow(() -> new Exception("Usuario não encontrado"));

    }
    public User createrUser(UserDTO data){
        User newUser = new User(data);
        return this.repository.save(newUser);
    }

    public List<User> getAllUsers() {
        return this.repository.findAll();
    }

}
