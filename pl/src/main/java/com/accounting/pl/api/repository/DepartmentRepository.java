package com.accounting.pl.api.repository;

import com.accounting.pl.entity.DepartmentEntity;
import com.accounting.pl.entity.RecordState;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<DepartmentEntity, Long> {

    Optional<DepartmentEntity> findFirstByCompanyIdOrderByIdDesc(int companyId);

    Optional<DepartmentEntity> findByIdAndCompanyIdAndRecordState(
            long id, int companyId, RecordState recordState);

    List<DepartmentEntity> findAllByCompanyIdAndRecordState(
            int companyId, RecordState recordState);
}
