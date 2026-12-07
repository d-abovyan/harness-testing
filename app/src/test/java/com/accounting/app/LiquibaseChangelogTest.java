package com.accounting.app;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("in-memory")
class LiquibaseChangelogTest {

    // The filename databases migrated before HT-20 recorded for pl:1..pl:6; it must not change, or Liquibase re-runs them.
    private static final String PL_CHANGELOG_FILENAME = "schema.sql";

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    LiquibaseChangelogTest(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Test
    void plChangesetsKeepTheirOriginalFilename() {
        List<Map<String, Object>> rows = jdbcTemplate.queryForList(
                "select id, author, filename from databasechangelog where author = 'pl' order by orderexecuted");

        assertThat(rows).extracting(row -> row.get("ID"))
                .containsExactly("1", "2", "3", "4", "5", "6");
        assertThat(rows).extracting(row -> row.get("FILENAME"))
                .containsOnly(PL_CHANGELOG_FILENAME);
    }
}
