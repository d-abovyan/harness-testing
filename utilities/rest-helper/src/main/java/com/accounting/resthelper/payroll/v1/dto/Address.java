package com.accounting.resthelper.payroll.v1.dto;

public record Address(
        String uuid,
        String name,
        String countryCode,
        String postalCode,
        String addressDetails) {
}
