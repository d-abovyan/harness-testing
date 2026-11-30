package com.accounting.resthelper.payroll.v1.dto;

import java.util.Set;

public record Contract(
        String uuid,
        Integer seqNum,
        String name,
        String description,
        Long salary,
        Integer weeklyHours,
        Integer vacationPerYear,
        String department,
        Set<String> positions) {
}
