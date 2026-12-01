package com.accounting.pl.api.service;

import static com.accounting.pl.constant.PlConstants.COMPANY_ID;

import com.accounting.pl.api.mapper.EmployeeMapper;
import com.accounting.pl.api.repository.EmployeeRepository;
import com.accounting.pl.entity.EmployeeEntity;
import com.accounting.pl.entity.RecordState;
import com.accounting.resthelper.payroll.v1.dto.Employee;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;

    @Autowired
    public EmployeeService(EmployeeRepository employeeRepository, EmployeeMapper employeeMapper) {
        this.employeeRepository = employeeRepository;
        this.employeeMapper = employeeMapper;
    }

    @Transactional
    public Employee save(Employee dto) {
        EmployeeEntity entity = employeeMapper.toEntity(dto);
        Optional<EmployeeEntity> last = employeeRepository.findFirstByCompanyIdOrderByIdDesc(COMPANY_ID);
        entity.setId(last.map(l -> l.getId() + 1).orElse(1L));
        entity.setSeqNum(last.map(l -> l.getSeqNum() + 1).orElse(1));
        entity.setCompanyId(COMPANY_ID);
        entity.setRecordState(RecordState.CURRENT);
        return employeeMapper.toDto(employeeRepository.save(entity));
    }

    public List<Employee> findAll() {
        return employeeRepository.findAllByCompanyIdAndRecordState(COMPANY_ID, RecordState.CURRENT)
                .stream()
                .map(employeeMapper::toDto)
                .toList();
    }

    public Optional<Employee> findByUuid(String uuid) {
        return findCurrent(uuid).map(employeeMapper::toDto);
    }

    @Transactional
    public Optional<Employee> update(String uuid, Employee dto) {
        Optional<EmployeeEntity> found = findCurrent(uuid);
        if (found.isEmpty()) {
            return Optional.empty();
        }
        EmployeeEntity entity = found.get();
        employeeMapper.updateEntity(dto, entity);
        return Optional.of(employeeMapper.toDto(employeeRepository.save(entity)));
    }

    @Transactional
    public boolean delete(String uuid) {
        Optional<EmployeeEntity> found = findCurrent(uuid);
        if (found.isEmpty()) {
            return false;
        }
        EmployeeEntity entity = found.get();
        entity.setRecordState(RecordState.DELETED);
        employeeRepository.save(entity);
        return true;
    }

    private Optional<EmployeeEntity> findCurrent(String uuid) {
        long id = Long.parseLong(uuid, 16);
        return employeeRepository.findByIdAndCompanyIdAndRecordState(id, COMPANY_ID, RecordState.CURRENT);
    }
}
