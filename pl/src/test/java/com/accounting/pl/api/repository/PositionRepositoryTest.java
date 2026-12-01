package com.accounting.pl.api.repository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.accounting.pl.entity.PositionEntity;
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
class PositionRepositoryTest {

    private static final int COMPANY = com.accounting.pl.constant.PlConstants.COMPANY_ID;
    private static final int OTHER_COMPANY = 20000;

    private final PositionRepository repository;
    private final JdbcTemplate jdbcTemplate;

    @Autowired
    PositionRepositoryTest(PositionRepository repository, JdbcTemplate jdbcTemplate) {
        this.repository = repository;
        this.jdbcTemplate = jdbcTemplate;
    }

    private static PositionEntity position(long id, int companyId, int seqNum) {
        PositionEntity entity = new PositionEntity();
        entity.setId(id);
        entity.setCompanyId(companyId);
        entity.setSeqNum(seqNum);
        entity.setName("Position " + seqNum);
        entity.setDescription("Description " + seqNum);
        return entity;
    }

    @Test
    void saveAndReadBack() {
        repository.save(position(1L, COMPANY, 1));
        repository.flush();

        PositionEntity found = repository.findById(1L).orElseThrow();

        assertThat(found.getName()).isEqualTo("Position 1");
        assertThat(found.getDescription()).isEqualTo("Description 1");
        assertThat(found.getSeqNum()).isEqualTo(1);
        assertThat(found.getCompanyId()).isEqualTo(COMPANY);
        assertThat(found.getRecordState()).isEqualTo(RecordState.CURRENT);
    }

    @Test
    void duplicateCompanyAndSeqNumViolatesUniqueConstraint() {
        repository.save(position(1L, COMPANY, 1));
        repository.flush();

        repository.save(position(2L, COMPANY, 1));

        assertThatThrownBy(repository::flush).isInstanceOf(DataIntegrityViolationException.class);
    }

    @Test
    void findFirstByCompanyIdOrderByIdDescReturnsHighestIdOfCompany() {
        repository.save(position(1L, COMPANY, 1));
        repository.save(position(3L, COMPANY, 2));
        repository.save(position(2L, COMPANY, 3));
        repository.save(position(9L, OTHER_COMPANY, 1));

        PositionEntity found = repository.findFirstByCompanyIdOrderByIdDesc(COMPANY).orElseThrow();

        assertThat(found.getId()).isEqualTo(3L);
    }

    @Test
    void findFirstByCompanyIdOrderByIdDescReturnsEmptyWhenNone() {
        repository.save(position(9L, OTHER_COMPANY, 1));

        assertThat(repository.findFirstByCompanyIdOrderByIdDesc(COMPANY)).isEmpty();
    }

    @Test
    void findByIdAndCompanyIdAndRecordStateFiltersOutDeleted() {
        PositionEntity deleted = position(2L, COMPANY, 2);
        deleted.setRecordState(RecordState.DELETED);
        repository.save(position(1L, COMPANY, 1));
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
        PositionEntity deleted = position(2L, COMPANY, 2);
        deleted.setRecordState(RecordState.DELETED);
        repository.save(position(1L, COMPANY, 1));
        repository.save(deleted);
        repository.save(position(3L, OTHER_COMPANY, 1));

        assertThat(repository.findAllByCompanyIdAndRecordState(COMPANY, RecordState.CURRENT))
                .extracting(PositionEntity::getId)
                .containsExactly(1L);
    }

    @Test
    void createdAtDefaultIsSetByDatabase() {
        repository.save(position(1L, COMPANY, 1));
        repository.flush();

        Object createdAt = jdbcTemplate.queryForObject(
                "select created_at from position where id = ?", Object.class, 1L);
        Object updatedAt = jdbcTemplate.queryForObject(
                "select updated_at from position where id = ?", Object.class, 1L);
        Object lastActionBy = jdbcTemplate.queryForObject(
                "select last_action_by from position where id = ?", Object.class, 1L);

        assertThat(createdAt).isNotNull();
        assertThat(updatedAt).isNull();
        assertThat(lastActionBy).isNull();
    }
}
