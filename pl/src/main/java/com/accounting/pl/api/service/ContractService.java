package com.accounting.pl.api.service;

import static com.accounting.pl.constant.PlConstants.COMPANY_ID;

import com.accounting.pl.api.mapper.ContractMapper;
import com.accounting.pl.api.repository.ContractRepository;
import com.accounting.pl.entity.ContractEntity;
import com.accounting.pl.entity.RecordState;
import com.accounting.resthelper.payroll.v1.dto.Contract;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ContractService {

    private final ContractRepository contractRepository;
    private final ContractMapper contractMapper;

    @Autowired
    public ContractService(ContractRepository contractRepository, ContractMapper contractMapper) {
        this.contractRepository = contractRepository;
        this.contractMapper = contractMapper;
    }

    @Transactional
    public Contract save(Contract dto) {
        ContractEntity entity = contractMapper.toEntity(dto);
        Optional<ContractEntity> last = contractRepository.findFirstByCompanyIdOrderByIdDesc(COMPANY_ID);
        entity.setId(last.map(l -> l.getId() + 1).orElse(1L));
        entity.setSeqNum(last.map(l -> l.getSeqNum() + 1).orElse(1));
        entity.setCompanyId(COMPANY_ID);
        entity.setRecordState(RecordState.CURRENT);
        return contractMapper.toDto(contractRepository.save(entity));
    }

    public List<Contract> findAll() {
        return contractRepository.findAllByCompanyIdAndRecordState(COMPANY_ID, RecordState.CURRENT)
                .stream()
                .map(contractMapper::toDto)
                .toList();
    }

    public Optional<Contract> findByUuid(String uuid) {
        return findCurrent(uuid).map(contractMapper::toDto);
    }

    @Transactional
    public Optional<Contract> update(String uuid, Contract dto) {
        Optional<ContractEntity> found = findCurrent(uuid);
        if (found.isEmpty()) {
            return Optional.empty();
        }
        ContractEntity entity = found.get();
        contractMapper.updateEntity(dto, entity);
        return Optional.of(contractMapper.toDto(contractRepository.save(entity)));
    }

    @Transactional
    public boolean delete(String uuid) {
        Optional<ContractEntity> found = findCurrent(uuid);
        if (found.isEmpty()) {
            return false;
        }
        ContractEntity entity = found.get();
        entity.setRecordState(RecordState.DELETED);
        contractRepository.save(entity);
        return true;
    }

    private Optional<ContractEntity> findCurrent(String uuid) {
        long id = Long.parseLong(uuid, 16);
        return contractRepository.findByIdAndCompanyIdAndRecordState(id, COMPANY_ID, RecordState.CURRENT);
    }
}
