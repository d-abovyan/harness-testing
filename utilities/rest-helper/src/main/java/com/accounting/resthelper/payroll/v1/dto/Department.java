package com.accounting.resthelper.payroll.v1.dto;

public record Department(
        String uuid,
        Integer seqNum,
        String name,
        String description,
        String head,
        String costCenter,
        String revenueCenter,
        Integer desiredSize) {
}
