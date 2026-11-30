package com.accounting.resthelper.payroll.v1.dto;

import java.time.LocalDate;

public record Employee(
        String uuid,
        Integer seqNum,
        String firstName,
        String lastName,
        String middleName,
        String phoneNumber,
        String email,
        String payment,
        String registrationAddress,
        String currentAddress,
        String contract,
        LocalDate startDate,
        LocalDate endDate) {
}
