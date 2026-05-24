package com.medisoft.bt03.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class RefundRequest {
    @NotBlank(message = "Mã giao dịch không được để trống")
    @Pattern(
            regexp = "^[A-Z0-9\\-]{3,20}$",
            message = "Mã giao dịch không hợp lệ. Chỉ chấp nhận chữ hoa, số và dấu gạch ngang"
    )
    private String transactionCode;

    @Positive(message = "Số tiền hoàn phải là số dương")
    private Double amount;
}