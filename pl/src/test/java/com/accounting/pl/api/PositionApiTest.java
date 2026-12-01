package com.accounting.pl.api;

import static com.accounting.pl.constant.PlConstants.COMPANY_ID;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Map;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("in-memory")
class PositionApiTest {

    private static final String URL = "/api/pl/v1/position";
    private static final String INSERT = "insert into position "
            + "(id, seq_num, name, description, record_state, company_id) values (?, ?, ?, ?, ?, ?)";

    private final MockMvc mockMvc;
    private final JdbcTemplate jdbcTemplate;

    @Autowired
    PositionApiTest(MockMvc mockMvc, JdbcTemplate jdbcTemplate) {
        this.mockMvc = mockMvc;
        this.jdbcTemplate = jdbcTemplate;
    }

    @BeforeEach
    void clearPositions() {
        jdbcTemplate.update("delete from position");
    }

    @AfterEach
    void clearPositionsAfter() {
        jdbcTemplate.update("delete from position");
    }

    @Test
    void postPositionCreatesRow() throws Exception {
        String body = "{\"name\":\"Accountant\",\"description\":\"Keeps the books\"}";

        String firstResponse = mockMvc.perform(
                        post(URL).contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.seqNum").value(1))
                .andExpect(jsonPath("$.name").value("Accountant"))
                .andExpect(jsonPath("$.description").value("Keeps the books"))
                .andReturn().getResponse().getContentAsString();

        Map<String, Object> row = jdbcTemplate.queryForMap("select * from position");
        long firstId = ((Number) row.get("id")).longValue();
        String firstUuid = com.jayway.jsonpath.JsonPath.read(firstResponse, "$.uuid");
        assertThat(firstUuid).isEqualTo(Long.toHexString(firstId));
        assertThat(row.get("company_id")).isEqualTo(com.accounting.pl.constant.PlConstants.COMPANY_ID);
        assertThat(row.get("record_state")).isEqualTo("CURRENT");
        assertThat(row.get("updated_at")).isNull();
        assertThat(row.get("last_action_by")).isNull();

        mockMvc.perform(get(URL + "/" + Long.toHexString(firstId)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.uuid").value(Long.toHexString(firstId)));

        mockMvc.perform(post(URL).contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.seqNum").value(2));

        Long secondId = jdbcTemplate.queryForObject(
                "select max(id) from position", Long.class);
        assertThat(secondId).isEqualTo(firstId + 1);
    }

    @Test
    void getPositionsListsCurrentOnly() throws Exception {
        jdbcTemplate.update(INSERT, 1, 1, "First", "d1", "CURRENT", COMPANY_ID);
        jdbcTemplate.update(INSERT, 2, 2, "Second", "d2", "CURRENT", COMPANY_ID);
        jdbcTemplate.update(INSERT, 3, 3, "Removed", "d3", "DELETED", COMPANY_ID);
        jdbcTemplate.update(INSERT, 4, 1, "Other company", "d4", "CURRENT", 20000);

        mockMvc.perform(get(URL))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[*].name", containsInAnyOrder("First", "Second")));
    }

    @Test
    void getPositionByUuidReturnsPosition() throws Exception {
        jdbcTemplate.update(INSERT, 255, 1, "Manager", "Leads", "CURRENT", COMPANY_ID);
        jdbcTemplate.update(INSERT, 256, 2, "Gone", "Removed", "DELETED", COMPANY_ID);

        mockMvc.perform(get(URL + "/ff"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.uuid").value("ff"))
                .andExpect(jsonPath("$.seqNum").value(1))
                .andExpect(jsonPath("$.name").value("Manager"))
                .andExpect(jsonPath("$.description").value("Leads"));

        mockMvc.perform(get(URL + "/ffff")).andExpect(status().isNotFound());
        mockMvc.perform(get(URL + "/100")).andExpect(status().isNotFound());
    }

    @Test
    void putPositionUpdatesNameAndDescription() throws Exception {
        jdbcTemplate.update(INSERT, 255, 1, "Old name", "Old description", "CURRENT", COMPANY_ID);
        String body = "{\"name\":\"New name\",\"description\":\"New description\",\"seqNum\":99}";

        mockMvc.perform(put(URL + "/ff").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.uuid").value("ff"))
                .andExpect(jsonPath("$.seqNum").value(1))
                .andExpect(jsonPath("$.name").value("New name"))
                .andExpect(jsonPath("$.description").value("New description"));

        Map<String, Object> row = jdbcTemplate.queryForMap("select * from position where id = 255");
        assertThat(row.get("name")).isEqualTo("New name");
        assertThat(row.get("description")).isEqualTo("New description");
        assertThat(row.get("seq_num")).isEqualTo(1);

        mockMvc.perform(put(URL + "/ffff").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isNotFound());
    }

    @Test
    void deletePositionSoftDeletes() throws Exception {
        jdbcTemplate.update(INSERT, 255, 1, "Manager", "Leads", "CURRENT", COMPANY_ID);

        mockMvc.perform(delete(URL + "/ff")).andExpect(status().isNoContent());

        String state = jdbcTemplate.queryForObject(
                "select record_state from position where id = 255", String.class);
        assertThat(state).isEqualTo("DELETED");

        mockMvc.perform(get(URL + "/ff")).andExpect(status().isNotFound());
        mockMvc.perform(delete(URL + "/ffff")).andExpect(status().isNotFound());
    }
}
