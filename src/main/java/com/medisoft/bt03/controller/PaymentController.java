package com.medisoft.bt03.controller;

import com.medisoft.bt03.model.dto.PaymentRequest;
import com.medisoft.bt03.model.dto.RefundRequest;
import com.medisoft.bt03.model.entity.Transaction;
import com.medisoft.bt03.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/domestic")
    public ResponseEntity<Transaction> domestic(
            @Valid @RequestBody PaymentRequest request
    ) {
        return ResponseEntity.ok(
                paymentService.processDomesticPayment(
                        request.getAmount(),
                        request.getCurrency()
                )
        );
    }

    @PostMapping("/international")
    public ResponseEntity<Transaction> international(
            @Valid @RequestBody PaymentRequest request
    ) {
        return ResponseEntity.ok(
                paymentService.processInternationalPayment(
                        request.getAmount(),
                        request.getCurrency()
                )
        );
    }

    @PostMapping("/refund")
    public ResponseEntity<Transaction> refund(
            @Valid @RequestBody RefundRequest request
    ) {
        return ResponseEntity.ok(
                paymentService.processRefund(
                        request.getTransactionCode(),
                        request.getAmount()
                )
        );
    }
}