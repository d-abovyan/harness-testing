package com.accounting.resthelper.payroll.v1.dto;

import com.accounting.resthelper.payroll.v1.enums.State;
import java.time.LocalDate;
import java.time.ZonedDateTime;

public record UnpaidLeave(
        String uuid,
        Integer seqNum,
        String name,
        String description,
        LocalDate startAt,
        LocalDate endAt,
        Integer workingDays,
        State state,
        String approvedBy,
        ZonedDateTime approvedAt) {
}
