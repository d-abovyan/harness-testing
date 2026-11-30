package com.accounting.resthelper.payroll.v1.dto;

public record Address(
        String uuid,
        String city,
        String postalCode,
        String addressDetails) {
}
