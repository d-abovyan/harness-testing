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
class DepartmentApiTest {

    private static final String URL = "/api/pl/v1/department";
    private static final String INSERT = "insert into department "
            + "(id, seq_num, name, description, head, cost_center, revenue_center, desired_size, "
            + "record_state, company_id) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    private final MockMvc mockMvc;
    private final JdbcTemplate jdbcTemplate;

    @Autowired
    DepartmentApiTest(MockMvc mockMvc, JdbcTemplate jdbcTemplate) {
        this.mockMvc = mockMvc;
        this.jdbcTemplate = jdbcTemplate;
    }

    @BeforeEach
    void clearDepartments() {
        jdbcTemplate.update("delete from department");
    }

    @AfterEach
    void clearDepartmentsAfter() {
        jdbcTemplate.update("delete from department");
    }

    @Test
    void postDepartmentCreatesRow() throws Exception {
        String body = "{\"name\":\"Finance\",\"description\":\"Money matters\",\"head\":\"ff\","
                + "\"costCenter\":\"CC-1\",\"revenueCenter\":\"RC-1\",\"desiredSize\":12}";

        String firstResponse = mockMvc.perform(
                        post(URL).contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.seqNum").value(1))
                .andExpect(jsonPath("$.name").value("Finance"))
                .andExpect(jsonPath("$.description").value("Money matters"))
                .andExpect(jsonPath("$.head").value("ff"))
                .andExpect(jsonPath("$.costCenter").value("CC-1"))
                .andExpect(jsonPath("$.revenueCenter").value("RC-1"))
                .andExpect(jsonPath("$.desiredSize").value(12))
                .andReturn().getResponse().getContentAsString();

        Map<String, Object> row = jdbcTemplate.queryForMap("select * from department");
        long firstId = ((Number) row.get("id")).longValue();
        String firstUuid = com.jayway.jsonpath.JsonPath.read(firstResponse, "$.uuid");
        assertThat(firstUuid).isEqualTo(Long.toHexString(firstId));
        assertThat(row.get("company_id")).isEqualTo(COMPANY_ID);
        assertThat(row.get("record_state")).isEqualTo("CURRENT");
        assertThat(((Number) row.get("head")).longValue()).isEqualTo(255L);
        assertThat(row.get("cost_center")).isEqualTo("CC-1");
        assertThat(row.get("revenue_center")).isEqualTo("RC-1");
        assertThat(((Number) row.get("desired_size")).intValue()).isEqualTo(12);
        assertThat(row.get("updated_at")).isNull();
        assertThat(row.get("last_action_by")).isNull();

        mockMvc.perform(post(URL).contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.seqNum").value(2));

        Long secondId = jdbcTemplate.queryForObject(
                "select max(id) from department", Long.class);
        assertThat(secondId).isEqualTo(firstId + 1);
    }

    @Test
    void getDepartmentsListsCurrentOnly() throws Exception {
        jdbcTemplate.update(INSERT, 1, 1, "First", "d1", 255, "CC-1", "RC-1", 5, "CURRENT", COMPANY_ID);
        jdbcTemplate.update(INSERT, 2, 2, "Second", "d2", 255, "CC-2", "RC-2", 6, "CURRENT", COMPANY_ID);
        jdbcTemplate.update(INSERT, 3, 3, "Removed", "d3", 255, "CC-3", "RC-3", 7, "DELETED", COMPANY_ID);
        jdbcTemplate.update(INSERT, 4, 1, "Other company", "d4", 255, "CC-4", "RC-4", 8, "CURRENT", 20000);

        mockMvc.perform(get(URL))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[*].name", containsInAnyOrder("First", "Second")));
    }

    @Test
    void getDepartmentByUuidReturnsDepartment() throws Exception {
        jdbcTemplate.update(INSERT, 255, 1, "Finance", "Money matters", 31, "CC-1", "RC-1", 12,
                "CURRENT", COMPANY_ID);
        jdbcTemplate.update(INSERT, 256, 2, "Gone", "Removed", 31, "CC-2", "RC-2", 3,
                "DELETED", COMPANY_ID);

        mockMvc.perform(get(URL + "/ff"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.uuid").value("ff"))
                .andExpect(jsonPath("$.seqNum").value(1))
                .andExpect(jsonPath("$.name").value("Finance"))
                .andExpect(jsonPath("$.description").value("Money matters"))
                .andExpect(jsonPath("$.head").value("1f"))
                .andExpect(jsonPath("$.costCenter").value("CC-1"))
                .andExpect(jsonPath("$.revenueCenter").value("RC-1"))
                .andExpect(jsonPath("$.desiredSize").value(12));

        mockMvc.perform(get(URL + "/ffff")).andExpect(status().isNotFound());
        mockMvc.perform(get(URL + "/" + Long.toHexString(256))).andExpect(status().isNotFound());
    }

    @Test
    void putDepartmentUpdatesFields() throws Exception {
        jdbcTemplate.update(INSERT, 255, 1, "Old name", "Old description", 255, "CC-old", "RC-old", 5,
                "CURRENT", COMPANY_ID);
        String body = "{\"name\":\"New name\",\"description\":\"New description\",\"head\":\"1f\","
                + "\"costCenter\":\"CC-2\",\"revenueCenter\":\"RC-2\",\"desiredSize\":20,\"seqNum\":99}";

        mockMvc.perform(put(URL + "/ff").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.uuid").value("ff"))
                .andExpect(jsonPath("$.seqNum").value(1))
                .andExpect(jsonPath("$.name").value("New name"))
                .andExpect(jsonPath("$.description").value("New description"))
                .andExpect(jsonPath("$.head").value("1f"))
                .andExpect(jsonPath("$.costCenter").value("CC-2"))
                .andExpect(jsonPath("$.revenueCenter").value("RC-2"))
                .andExpect(jsonPath("$.desiredSize").value(20));

        Map<String, Object> row = jdbcTemplate.queryForMap("select * from department where id = 255");
        assertThat(row.get("name")).isEqualTo("New name");
        assertThat(row.get("description")).isEqualTo("New description");
        assertThat(((Number) row.get("head")).longValue()).isEqualTo(31L);
        assertThat(row.get("cost_center")).isEqualTo("CC-2");
        assertThat(row.get("revenue_center")).isEqualTo("RC-2");
        assertThat(((Number) row.get("desired_size")).intValue()).isEqualTo(20);
        assertThat(((Number) row.get("seq_num")).intValue()).isEqualTo(1);

        mockMvc.perform(put(URL + "/ffff").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isNotFound());
    }

    @Test
    void deleteDepartmentSoftDeletes() throws Exception {
        jdbcTemplate.update(INSERT, 255, 1, "Finance", "Money matters", 255, "CC-1", "RC-1", 12,
                "CURRENT", COMPANY_ID);

        mockMvc.perform(delete(URL + "/ff")).andExpect(status().isNoContent());

        String state = jdbcTemplate.queryForObject(
                "select record_state from department where id = 255", String.class);
        assertThat(state).isEqualTo("DELETED");

        mockMvc.perform(get(URL + "/ff")).andExpect(status().isNotFound());
        mockMvc.perform(delete(URL + "/ffff")).andExpect(status().isNotFound());
    }
}
