package com.accounting.pl.api.repository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.accounting.pl.constant.PlConstants;
import com.accounting.pl.entity.ContractEntity;
import com.accounting.pl.entity.RecordState;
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
class ContractRepositoryTest {

    private static final int COMPANY = PlConstants.COMPANY_ID;
    private static final int OTHER_COMPANY = 20000;

    private final ContractRepository repository;
    private final JdbcTemplate jdbcTemplate;

    @Autowired
    ContractRepositoryTest(ContractRepository repository, JdbcTemplate jdbcTemplate) {
        this.repository = repository;
        this.jdbcTemplate = jdbcTemplate;
    }

    private static ContractEntity contract(long id, int companyId, int seqNum) {
        ContractEntity entity = new ContractEntity();
        entity.setId(id);
        entity.setCompanyId(companyId);
        entity.setSeqNum(seqNum);
        entity.setName("Contract " + seqNum);
        entity.setDescription("Description " + seqNum);
        entity.setSalary(500000L + seqNum);
        entity.setWeeklyHours(40);
        entity.setVacationPerYear(20 + seqNum);
        entity.setDepartment(100L + seqNum);
        entity.setPosition(200L + seqNum);
        return entity;
    }

    @Test
    void saveAndReadBack() {
        repository.save(contract(1L, COMPANY, 1));
        repository.flush();

        ContractEntity found = repository.findById(1L).orElseThrow();

        assertThat(found.getName()).isEqualTo("Contract 1");
        assertThat(found.getDescription()).isEqualTo("Description 1");
        assertThat(found.getSalary()).isEqualTo(500001L);
        assertThat(found.getWeeklyHours()).isEqualTo(40);
        assertThat(found.getVacationPerYear()).isEqualTo(21);
        assertThat(found.getDepartment()).isEqualTo(101L);
        assertThat(found.getPosition()).isEqualTo(201L);
        assertThat(found.getSeqNum()).isEqualTo(1);
        assertThat(found.getCompanyId()).isEqualTo(COMPANY);
        assertThat(found.getRecordState()).isEqualTo(RecordState.CURRENT);
    }

    @Test
    void duplicateCompanyAndSeqNumViolatesUniqueConstraint() {
        repository.save(contract(1L, COMPANY, 1));
        repository.flush();

        repository.save(contract(2L, COMPANY, 1));

        assertThatThrownBy(repository::flush).isInstanceOf(DataIntegrityViolationException.class);
    }

    @Test
    void findFirstByCompanyIdOrderByIdDescReturnsHighestIdOfCompany() {
        repository.save(contract(1L, COMPANY, 1));
        repository.save(contract(3L, COMPANY, 2));
        repository.save(contract(2L, COMPANY, 3));
        repository.save(contract(9L, OTHER_COMPANY, 1));

        ContractEntity found = repository.findFirstByCompanyIdOrderByIdDesc(COMPANY).orElseThrow();

        assertThat(found.getId()).isEqualTo(3L);
    }

    @Test
    void findFirstByCompanyIdOrderByIdDescReturnsEmptyWhenNone() {
        repository.save(contract(9L, OTHER_COMPANY, 1));

        assertThat(repository.findFirstByCompanyIdOrderByIdDesc(COMPANY)).isEmpty();
    }

    @Test
    void findByIdAndCompanyIdAndRecordStateFiltersOutDeleted() {
        ContractEntity deleted = contract(2L, COMPANY, 2);
        deleted.setRecordState(RecordState.DELETED);
        repository.save(contract(1L, COMPANY, 1));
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
        ContractEntity deleted = contract(2L, COMPANY, 2);
        deleted.setRecordState(RecordState.DELETED);
        repository.save(contract(1L, COMPANY, 1));
        repository.save(deleted);
        repository.save(contract(3L, OTHER_COMPANY, 1));

        assertThat(repository.findAllByCompanyIdAndRecordState(COMPANY, RecordState.CURRENT))
                .extracting(ContractEntity::getId)
                .containsExactly(1L);
    }

    @Test
    void createdAtDefaultIsSetByDatabase() {
        repository.save(contract(1L, COMPANY, 1));
        repository.flush();

        Object createdAt = jdbcTemplate.queryForObject(
                "select created_at from contract where id = ?", Object.class, 1L);
        Object updatedAt = jdbcTemplate.queryForObject(
                "select updated_at from contract where id = ?", Object.class, 1L);
        Object lastActionBy = jdbcTemplate.queryForObject(
                "select last_action_by from contract where id = ?", Object.class, 1L);

        assertThat(createdAt).isNotNull();
        assertThat(updatedAt).isNull();
        assertThat(lastActionBy).isNull();
    }

    @Test
    void missingSalaryIsRejectedByDatabase() {
        ContractEntity entity = contract(1L, COMPANY, 1);
        entity.setSalary(null);

        repository.save(entity);

        assertThatThrownBy(repository::flush).isInstanceOf(DataIntegrityViolationException.class);
    }

    @Test
    void nullDepartmentAndPositionSaveAndReadBack() {
        ContractEntity entity = contract(1L, COMPANY, 1);
        entity.setDepartment(null);
        entity.setPosition(null);
        repository.save(entity);
        repository.flush();

        ContractEntity found = repository.findById(1L).orElseThrow();

        assertThat(found.getDepartment()).isNull();
        assertThat(found.getPosition()).isNull();
    }
}
