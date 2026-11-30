package com.accounting.resthelper.payroll.v1.dto;

import com.accounting.resthelper.payroll.v1.enums.PaymentMethod;

public record Payment(
        String uuid,
        PaymentMethod method,
        String accountNumber,
        String bankName) {
}
