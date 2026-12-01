package com.accounting.pl.api.repository;

import com.accounting.pl.entity.PositionEntity;
import com.accounting.pl.entity.RecordState;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PositionRepository extends JpaRepository<PositionEntity, Long> {

    Optional<PositionEntity> findFirstByCompanyIdOrderByIdDesc(int companyId);

    Optional<PositionEntity> findByIdAndCompanyIdAndRecordState(
            long id, int companyId, RecordState recordState);

    List<PositionEntity> findAllByCompanyIdAndRecordState(int companyId, RecordState recordState);
}
