package com.accounting.resthelper.payroll.v1.dto;

public record Payslip(
        String uuid,
        String period,
        String employee,
        Long grossWage,
        Long bonus,
        Long vacation,
        Long otherPayment,
        Long incomeTax,
        Long socialPay,
        Long otherStateDeductions,
        Long otherDeductions,
        Integer workedHours,
        Integer totalHours) {
}
