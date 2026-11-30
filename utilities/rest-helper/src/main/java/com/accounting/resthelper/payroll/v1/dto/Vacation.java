package com.accounting.resthelper.payroll.v1.dto;

import com.accounting.resthelper.payroll.v1.enums.State;
import com.accounting.resthelper.payroll.v1.enums.VacationType;
import java.time.LocalDate;
import java.time.ZonedDateTime;

public record Vacation(
        String uuid,
        Integer seqNum,
        String name,
        String description,
        LocalDate startAt,
        LocalDate endAt,
        Integer workingDays,
        State state,
        VacationType type,
        LocalDate requestedAt,
        String approvedBy,
        ZonedDateTime approvedAt) {
}
