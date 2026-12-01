package com.accounting.pl.api.repository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.accounting.pl.constant.PlConstants;
import com.accounting.pl.entity.EmployeeEntity;
import com.accounting.pl.entity.RecordState;
import com.accounting.resthelper.payroll.v1.enums.PaymentMethod;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@ActiveProfiles("in-memory")
class EmployeeRepositoryTest {

    private static final int COMPANY = PlConstants.COMPANY_ID;
    private static final int OTHER_COMPANY = 20000;

    private final EmployeeRepository repository;
    private final JdbcTemplate jdbcTemplate;

    @Autowired
    EmployeeRepositoryTest(EmployeeRepository repository, JdbcTemplate jdbcTemplate) {
        this.repository = repository;
        this.jdbcTemplate = jdbcTemplate;
    }

    private static EmployeeEntity employee(long id, int companyId, int seqNum) {
        EmployeeEntity entity = new EmployeeEntity();
        entity.setId(id);
        entity.setCompanyId(companyId);
        entity.setSeqNum(seqNum);
        entity.setFirstName("First " + seqNum);
        entity.setLastName("Last " + seqNum);
        entity.setContract(300L + seqNum);
        entity.setStartDate(LocalDate.of(2026, 1, 1));
        return entity;
    }

    @Test
    void saveAndReadBack() {
        EmployeeEntity entity = employee(1L, COMPANY, 1);
        entity.setMiddleName("Middle 1");
        entity.setPhoneNumber("+37411111111");
        entity.setEmail("e1@example.com");
        entity.setPayment(PaymentMethod.BANK);
        entity.setRegistrationAddress(401L);
        entity.setCurrentAddress(402L);
        entity.setEndDate(LocalDate.of(2026, 12, 31));
        repository.save(entity);
        repository.flush();

        EmployeeEntity found = repository.findById(1L).orElseThrow();

        assertThat(found.getFirstName()).isEqualTo("First 1");
        assertThat(found.getLastName()).isEqualTo("Last 1");
        assertThat(found.getMiddleName()).isEqualTo("Middle 1");
        assertThat(found.getPhoneNumber()).isEqualTo("+37411111111");
        assertThat(found.getEmail()).isEqualTo("e1@example.com");
        assertThat(found.getPayment()).isEqualTo(PaymentMethod.BANK);
        assertThat(found.getRegistrationAddress()).isEqualTo(401L);
        assertThat(found.getCurrentAddress()).isEqualTo(402L);
        assertThat(found.getContract()).isEqualTo(301L);
        assertThat(found.getStartDate()).isEqualTo(LocalDate.of(2026, 1, 1));
        assertThat(found.getEndDate()).isEqualTo(LocalDate.of(2026, 12, 31));
        assertThat(found.getSeqNum()).isEqualTo(1);
        assertThat(found.getCompanyId()).isEqualTo(COMPANY);
        assertThat(found.getRecordState()).isEqualTo(RecordState.CURRENT);
    }

    @Test
    void duplicateCompanyAndSeqNumViolatesUniqueConstraint() {
        repository.save(employee(1L, COMPANY, 1));
        repository.flush();

        repository.save(employee(2L, COMPANY, 1));

        assertThatThrownBy(repository::flush).isInstanceOf(DataIntegrityViolationException.class);
    }

    @Test
    void findFirstByCompanyIdOrderByIdDescReturnsHighestIdOfCompany() {
        repository.save(employee(1L, COMPANY, 1));
        repository.save(employee(3L, COMPANY, 2));
        repository.save(employee(2L, COMPANY, 3));
        repository.save(employee(9L, OTHER_COMPANY, 1));

        EmployeeEntity found = repository.findFirstByCompanyIdOrderByIdDesc(COMPANY).orElseThrow();

        assertThat(found.getId()).isEqualTo(3L);
    }

    @Test
    void findFirstByCompanyIdOrderByIdDescReturnsEmptyWhenNone() {
        repository.save(employee(9L, OTHER_COMPANY, 1));

        assertThat(repository.findFirstByCompanyIdOrderByIdDesc(COMPANY)).isEmpty();
    }

    @Test
    void findByIdAndCompanyIdAndRecordStateFiltersOutDeleted() {
        EmployeeEntity deleted = employee(2L, COMPANY, 2);
        deleted.setRecordState(RecordState.DELETED);
        repository.save(employee(1L, COMPANY, 1));
        repository.save(deleted);

        assertThat(repository.findByIdAndCompanyIdAndRecordState(1L, COMPANY, RecordState.CURRENT))
                .isPresent();
        assertThat(repository.findByIdAndCompanyIdAndRecordState(2L, COMPANY, RecordState.CURRENT))
                .isEmpty();
        assertThat(repository.findByIdAndCompanyIdAndRecordState(
                        1L, OTHER_COMPANY, RecordState.CURRENT))
                .isEmpty();
    }

    @Test
    void findAllByCompanyIdAndRecordStateFiltersOutDeleted() {
        EmployeeEntity deleted = employee(2L, COMPANY, 2);
        deleted.setRecordState(RecordState.DELETED);
        repository.save(employee(1L, COMPANY, 1));
        repository.save(deleted);
        repository.save(employee(3L, OTHER_COMPANY, 1));

        assertThat(repository.findAllByCompanyIdAndRecordState(COMPANY, RecordState.CURRENT))
                .extracting(EmployeeEntity::getId)
                .containsExactly(1L);
    }

    @Test
    void createdAtDefaultIsSetByDatabase() {
        repository.save(employee(1L, COMPANY, 1));
        repository.flush();

        Object createdAt = jdbcTemplate.queryForObject(
                "select created_at from employee where id = ?", Object.class, 1L);
        Object updatedAt = jdbcTemplate.queryForObject(
                "select updated_at from employee where id = ?", Object.class, 1L);
        Object lastActionBy = jdbcTemplate.queryForObject(
                "select last_action_by from employee where id = ?", Object.class, 1L);

        assertThat(createdAt).isNotNull();
        assertThat(updatedAt).isNull();
        assertThat(lastActionBy).isNull();
    }

    @Test
    void missingContractIsRejectedByDatabase() {
        EmployeeEntity entity = employee(1L, COMPANY, 1);
        entity.setContract(null);

        repository.save(entity);

        assertThatThrownBy(repository::flush).isInstanceOf(DataIntegrityViolationException.class);
    }

    @Test
    void missingStartDateIsRejectedByDatabase() {
        EmployeeEntity entity = employee(1L, COMPANY, 1);
        entity.setStartDate(null);

        repository.save(entity);

        assertThatThrownBy(repository::flush).isInstanceOf(DataIntegrityViolationException.class);
    }

    @Test
    void onlyRequiredFieldsSaveAndReadBack() {
        repository.save(employee(1L, COMPANY, 1));
        repository.flush();

        EmployeeEntity found = repository.findById(1L).orElseThrow();

        assertThat(found.getFirstName()).isEqualTo("First 1");
        assertThat(found.getLastName()).isEqualTo("Last 1");
        assertThat(found.getContract()).isEqualTo(301L);
        assertThat(found.getStartDate()).isEqualTo(LocalDate.of(2026, 1, 1));
        assertThat(found.getMiddleName()).isNull();
        assertThat(found.getPhoneNumber()).isNull();
        assertThat(found.getEmail()).isNull();
        assertThat(found.getRegistrationAddress()).isNull();
        assertThat(found.getCurrentAddress()).isNull();
        assertThat(found.getEndDate()).isNull();
    }
}
