package com.accounting.pl.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import java.time.ZonedDateTime;
import lombok.Getter;
import lombok.Setter;

@MappedSuperclass
@Getter
@Setter
public abstract class BaseEntity {

    @Id
    private long id;

    @Column(name = "seq_num")
    private int seqNum;

    @Enumerated(EnumType.STRING)
    @Column(name = "record_state")
    private RecordState recordState = RecordState.CURRENT;

    @Column(name = "company_id")
    private int companyId;

    @Column(name = "created_at", insertable = false, updatable = false)
    private ZonedDateTime createdAt;

    @Column(name = "updated_at")
    private ZonedDateTime updatedAt;

    @Column(name = "last_action_by")
    private Long lastActionBy;
}
