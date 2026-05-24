package com.medisoft.bt03.service;

import com.medisoft.bt03.annotation.RequireManagerApproval;
import com.medisoft.bt03.annotation.RequireOtp;
import com.medisoft.bt03.model.entity.Transaction;
import com.medisoft.bt03.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final TransactionRepository transactionRepository;

    public Transaction processDomesticPayment(Double amount, String currency) {
        Transaction tx = new Transaction();
        tx.setTransactionCode("DOM-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        tx.setAmount(amount);
        tx.setCurrency(currency);
        tx.setType("DOMESTIC");
        return transactionRepository.save(tx);
    }

    @RequireOtp
    public Transaction processInternationalPayment(Double amount, String currency) {
        Transaction tx = new Transaction();
        tx.setTransactionCode("INT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        tx.setAmount(amount);
        tx.setCurrency(currency);
        tx.setType("INTERNATIONAL");
        return transactionRepository.save(tx);
    }

    @RequireManagerApproval
    public Transaction processRefund(String transactionCode, Double amount) {
        Transaction original = transactionRepository
                .findByTransactionCode(transactionCode)
                .orElseThrow(() -> new RuntimeException(
                        "Không tìm thấy giao dịch: " + transactionCode));

        Transaction refund = new Transaction();
        refund.setTransactionCode("REF-" + transactionCode);
        refund.setAmount(amount);
        refund.setCurrency(original.getCurrency());
        refund.setType("REFUND");
        return transactionRepository.save(refund);
    }
}