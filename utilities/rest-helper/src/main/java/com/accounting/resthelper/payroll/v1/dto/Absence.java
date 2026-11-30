package com.accounting.resthelper.payroll.v1.dto;

import java.time.LocalDate;

public record Absence(
        String uuid,
        Integer seqNum,
        String name,
        String description,
        LocalDate startAt,
        LocalDate endAt,
        Integer workingDays) {
}
