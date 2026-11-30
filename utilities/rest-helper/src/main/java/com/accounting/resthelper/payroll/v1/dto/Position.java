package com.accounting.resthelper.payroll.v1.dto;

public record Position(
        String uuid,
        Integer seqNum,
        String name,
        String description) {
}
