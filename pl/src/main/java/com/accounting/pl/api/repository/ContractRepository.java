package com.accounting.pl.api.repository;

import com.accounting.pl.entity.ContractEntity;
import com.accounting.pl.entity.RecordState;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContractRepository extends JpaRepository<ContractEntity, Long> {

    Optional<ContractEntity> findFirstByCompanyIdOrderByIdDesc(int companyId);

    Optional<ContractEntity> findByIdAndCompanyIdAndRecordState(
            long id, int companyId, RecordState recordState);

    List<ContractEntity> findAllByCompanyIdAndRecordState(
            int companyId, RecordState recordState);
}
