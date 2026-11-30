package com.accounting.resthelper.payroll.v1.dto;

import com.accounting.resthelper.payroll.v1.enums.SickLeaveType;
import java.time.LocalDate;

public record SickLeave(
        String uuid,
        Integer seqNum,
        String name,
        String description,
        LocalDate startAt,
        LocalDate endAt,
        Integer workingDays,
        SickLeaveType type,
        Boolean documented,
        String continueFor) {
}
