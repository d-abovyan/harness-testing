package com.accounting.resthelper.payroll.v1.dto;

import java.time.ZonedDateTime;

public record Period(
        String uuid,
        String code,
        Integer year,
        Integer month,
        Boolean closed,
        ZonedDateTime closedAt) {
}
