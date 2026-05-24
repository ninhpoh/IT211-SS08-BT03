package com.medisoft.bt03.model.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class PaymentRequest {
    @NotNull(message = "Số tiền không được để trống")
    @Positive(message = "Số tiền phải là số dương")
    private Double amount;

    @NotNull(message = "Đơn vị tiền tệ không được để trống")
    private String currency;
}