package com.accounting.pl.api.repository;

import com.accounting.pl.entity.AddressEntity;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<AddressEntity, Long> {

    Optional<AddressEntity> findByIdAndCompanyId(long id, int companyId);

    List<AddressEntity> findAllByCompanyId(int companyId);
}
