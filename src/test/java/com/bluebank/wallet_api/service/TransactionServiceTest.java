package com.bluebank.wallet_api.service;

import com.bluebank.wallet_api.dto.TransactionDTO;
import com.bluebank.wallet_api.model.User;
import com.bluebank.wallet_api.repository.UserRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;
import com.bluebank.wallet_api.enums.UserType;
import java.math.BigDecimal;

// APENAS imports do JUnit 5 (Jupyter)
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
public class TransactionServiceTest {

    @Autowired
    private TransactionService transactionService;

    @Autowired
    private UserRepository userRepository;

    @Test
    @DisplayName("Deve realizar transferências com sucesso")
    void createTransactionSucesso() throws Exception {
        // Correção: UserType.COMMON (Você escreveu CAMMON)
        User payer = new User();
        payer.setFirstName("Mayko");
        payer.setBalance(new BigDecimal("100.00"));
        payer.setUserType(UserType.COMMON);
        payer.setDocument("123456789");
        payer.setEmail("joao@test.com");
        userRepository.save(payer);

        User payee = new User();
        payee.setFirstName("Loja de Tech");
        payee.setBalance(new BigDecimal("0.00"));
        payee.setUserType(UserType.MERCHANT);
        payee.setDocument("135489754");
        payee.setEmail("loja@test.com");
        userRepository.save(payee);

        TransactionDTO dto = new TransactionDTO(new BigDecimal("50.00"), payer.getId(), payee.getId());

        transactionService.createTransaction(dto);

        User updatePayer = userRepository.findById(payer.getId()).get();
        User updatePayee = userRepository.findById(payee.getId()).get();

        // Correção: Agora usamos apenas assertEquals (do JUnit 5)
        assertEquals(new BigDecimal("50.00"), updatePayer.getBalance());
        assertEquals(new BigDecimal("50.00"), updatePayee.getBalance());
    }

    @Test
    @DisplayName("Deve lançar exceção quando o pagador for um Lojista")
    void createTransactionErroMerchant() {
        User merchantPayer = new User();
        merchantPayer.setUserType(UserType.MERCHANT);
        merchantPayer.setBalance(new BigDecimal("10.00"));
        userRepository.save(merchantPayer);

        User payee = new User();
        payee.setBalance(new BigDecimal("0.00"));
        userRepository.save(payee);

        TransactionDTO dto = new TransactionDTO(new BigDecimal("10.00"), merchantPayer.getId(), payee.getId());


        assertThrows(Exception.class, () -> {
            transactionService.createTransaction(dto);
        });
    }
}