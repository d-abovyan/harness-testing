package com.accounting.pl.api.repository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.accounting.pl.entity.DepartmentEntity;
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
class DepartmentRepositoryTest {

    private static final int COMPANY = com.accounting.pl.constant.PlConstants.COMPANY_ID;
    private static final int OTHER_COMPANY = 20000;

    private final DepartmentRepository repository;
    private final JdbcTemplate jdbcTemplate;

    @Autowired
    DepartmentRepositoryTest(DepartmentRepository repository, JdbcTemplate jdbcTemplate) {
        this.repository = repository;
        this.jdbcTemplate = jdbcTemplate;
    }

    private static DepartmentEntity department(long id, int companyId, int seqNum) {
        DepartmentEntity entity = new DepartmentEntity();
        entity.setId(id);
        entity.setCompanyId(companyId);
        entity.setSeqNum(seqNum);
        entity.setName("Department " + seqNum);
        entity.setDescription("Description " + seqNum);
        entity.setHead(100L + seqNum);
        entity.setCostCenter("CC-" + seqNum);
        entity.setRevenueCenter("RC-" + seqNum);
        entity.setDesiredSize(10 + seqNum);
        return entity;
    }

    @Test
    void saveAndReadBack() {
        repository.save(department(1L, COMPANY, 1));
        repository.flush();

        DepartmentEntity found = repository.findById(1L).orElseThrow();

        assertThat(found.getName()).isEqualTo("Department 1");
        assertThat(found.getDescription()).isEqualTo("Description 1");
        assertThat(found.getHead()).isEqualTo(101L);
        assertThat(found.getCostCenter()).isEqualTo("CC-1");
        assertThat(found.getRevenueCenter()).isEqualTo("RC-1");
        assertThat(found.getDesiredSize()).isEqualTo(11);
        assertThat(found.getSeqNum()).isEqualTo(1);
        assertThat(found.getCompanyId()).isEqualTo(COMPANY);
        assertThat(found.getRecordState()).isEqualTo(RecordState.CURRENT);
    }

    @Test
    void duplicateCompanyAndSeqNumViolatesUniqueConstraint() {
        repository.save(department(1L, COMPANY, 1));
        repository.flush();

        repository.save(department(2L, COMPANY, 1));

        assertThatThrownBy(repository::flush).isInstanceOf(DataIntegrityViolationException.class);
    }

    @Test
    void findFirstByCompanyIdOrderByIdDescReturnsHighestIdOfCompany() {
        repository.save(department(1L, COMPANY, 1));
        repository.save(department(3L, COMPANY, 2));
        repository.save(department(2L, COMPANY, 3));
        repository.save(department(9L, OTHER_COMPANY, 1));

        DepartmentEntity found = repository.findFirstByCompanyIdOrderByIdDesc(COMPANY).orElseThrow();

        assertThat(found.getId()).isEqualTo(3L);
    }

    @Test
    void findFirstByCompanyIdOrderByIdDescReturnsEmptyWhenNone() {
        repository.save(department(9L, OTHER_COMPANY, 1));

        assertThat(repository.findFirstByCompanyIdOrderByIdDesc(COMPANY)).isEmpty();
    }

    @Test
    void findByIdAndCompanyIdAndRecordStateFiltersOutDeleted() {
        DepartmentEntity deleted = department(2L, COMPANY, 2);
        deleted.setRecordState(RecordState.DELETED);
        repository.save(department(1L, COMPANY, 1));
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
        DepartmentEntity deleted = department(2L, COMPANY, 2);
        deleted.setRecordState(RecordState.DELETED);
        repository.save(department(1L, COMPANY, 1));
        repository.save(deleted);
        repository.save(department(3L, OTHER_COMPANY, 1));

        assertThat(repository.findAllByCompanyIdAndRecordState(COMPANY, RecordState.CURRENT))
                .extracting(DepartmentEntity::getId)
                .containsExactly(1L);
    }

    @Test
    void createdAtDefaultIsSetByDatabase() {
        repository.save(department(1L, COMPANY, 1));
        repository.flush();

        Object createdAt = jdbcTemplate.queryForObject(
                "select created_at from department where id = ?", Object.class, 1L);
        Object updatedAt = jdbcTemplate.queryForObject(
                "select updated_at from department where id = ?", Object.class, 1L);
        Object lastActionBy = jdbcTemplate.queryForObject(
                "select last_action_by from department where id = ?", Object.class, 1L);

        assertThat(createdAt).isNotNull();
        assertThat(updatedAt).isNull();
        assertThat(lastActionBy).isNull();
    }

    @Test
    void missingHeadIsRejectedByDatabase() {
        DepartmentEntity entity = department(1L, COMPANY, 1);
        entity.setHead(null);

        repository.save(entity);

        assertThatThrownBy(repository::flush).isInstanceOf(DataIntegrityViolationException.class);
    }
}
