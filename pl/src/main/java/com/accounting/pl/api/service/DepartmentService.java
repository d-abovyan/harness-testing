package com.accounting.pl.api.service;

import static com.accounting.pl.constant.PlConstants.COMPANY_ID;

import com.accounting.pl.api.mapper.DepartmentMapper;
import com.accounting.pl.api.repository.DepartmentRepository;
import com.accounting.pl.entity.DepartmentEntity;
import com.accounting.pl.entity.RecordState;
import com.accounting.resthelper.payroll.v1.dto.Department;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final DepartmentMapper departmentMapper;

    @Autowired
    public DepartmentService(DepartmentRepository departmentRepository, DepartmentMapper departmentMapper) {
        this.departmentRepository = departmentRepository;
        this.departmentMapper = departmentMapper;
    }

    @Transactional
    public Department save(Department dto) {
        DepartmentEntity entity = departmentMapper.toEntity(dto);
        Optional<DepartmentEntity> last = departmentRepository.findFirstByCompanyIdOrderByIdDesc(COMPANY_ID);
        entity.setId(last.map(l -> l.getId() + 1).orElse(1L));
        entity.setSeqNum(last.map(l -> l.getSeqNum() + 1).orElse(1));
        entity.setCompanyId(COMPANY_ID);
        entity.setRecordState(RecordState.CURRENT);
        return departmentMapper.toDto(departmentRepository.save(entity));
    }

    public List<Department> findAll() {
        return departmentRepository.findAllByCompanyIdAndRecordState(COMPANY_ID, RecordState.CURRENT)
                .stream()
                .map(departmentMapper::toDto)
                .toList();
    }

    public Optional<Department> findByUuid(String uuid) {
        return findCurrent(uuid).map(departmentMapper::toDto);
    }

    @Transactional
    public Optional<Department> update(String uuid, Department dto) {
        Optional<DepartmentEntity> found = findCurrent(uuid);
        if (found.isEmpty()) {
            return Optional.empty();
        }
        DepartmentEntity entity = found.get();
        departmentMapper.updateEntity(dto, entity);
        return Optional.of(departmentMapper.toDto(departmentRepository.save(entity)));
    }

    @Transactional
    public boolean delete(String uuid) {
        Optional<DepartmentEntity> found = findCurrent(uuid);
        if (found.isEmpty()) {
            return false;
        }
        DepartmentEntity entity = found.get();
        entity.setRecordState(RecordState.DELETED);
        departmentRepository.save(entity);
        return true;
    }

    private Optional<DepartmentEntity> findCurrent(String uuid) {
        long id = Long.parseLong(uuid, 16);
        return departmentRepository.findByIdAndCompanyIdAndRecordState(id, COMPANY_ID, RecordState.CURRENT);
    }
}
