package com.accounting.pl.api.repository;

import com.accounting.pl.entity.EmployeeEntity;
import com.accounting.pl.entity.RecordState;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<EmployeeEntity, Long> {

    Optional<EmployeeEntity> findFirstByCompanyIdOrderByIdDesc(int companyId);

    Optional<EmployeeEntity> findByIdAndCompanyIdAndRecordState(
            long id, int companyId, RecordState recordState);

    List<EmployeeEntity> findAllByCompanyIdAndRecordState(
            int companyId, RecordState recordState);
}
