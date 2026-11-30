package com.accounting.resthelper.payroll.v1.dto;

import com.accounting.resthelper.payroll.v1.enums.State;
import java.time.ZonedDateTime;

public record Timesheet(
        String uuid,
        String department,
        String period,
        Integer day1,
        Integer day2,
        Integer day3,
        Integer day4,
        Integer day5,
        Integer day6,
        Integer day7,
        Integer day8,
        Integer day9,
        Integer day10,
        Integer day11,
        Integer day12,
        Integer day13,
        Integer day14,
        Integer day15,
        Integer day16,
        Integer day17,
        Integer day18,
        Integer day19,
        Integer day20,
        Integer day21,
        Integer day22,
        Integer day23,
        Integer day24,
        Integer day25,
        Integer day26,
        Integer day27,
        Integer day28,
        Integer day29,
        Integer day30,
        Integer day31,
        State state,
        String approvedBy,
        ZonedDateTime approvedAt) {
}
