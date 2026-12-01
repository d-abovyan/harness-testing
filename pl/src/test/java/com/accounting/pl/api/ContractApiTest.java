package com.accounting.pl.api;

import static com.accounting.pl.constant.PlConstants.COMPANY_ID;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.nullValue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.jayway.jsonpath.JsonPath;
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
class ContractApiTest {

    private static final String URL = "/api/pl/v1/contract";
    private static final String INSERT = "insert into contract "
            + "(id, seq_num, name, description, salary, weekly_hours, vacation_per_year, department, "
            + "position, record_state, company_id) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    private final MockMvc mockMvc;
    private final JdbcTemplate jdbcTemplate;

    @Autowired
    ContractApiTest(MockMvc mockMvc, JdbcTemplate jdbcTemplate) {
        this.mockMvc = mockMvc;
        this.jdbcTemplate = jdbcTemplate;
    }

    @BeforeEach
    void clearContracts() {
        jdbcTemplate.update("delete from contract");
    }

    @AfterEach
    void clearContractsAfter() {
        jdbcTemplate.update("delete from contract");
    }

    @Test
    void postContractCreatesRow() throws Exception {
        String body = "{\"name\":\"Standard\",\"description\":\"Full time\",\"salary\":250000,"
                + "\"weeklyHours\":35,\"vacationPerYear\":24,\"department\":\"ff\",\"positions\":[\"1f\"]}";

        String firstResponse = mockMvc.perform(
                        post(URL).contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.seqNum").value(1))
                .andExpect(jsonPath("$.name").value("Standard"))
                .andExpect(jsonPath("$.description").value("Full time"))
                .andExpect(jsonPath("$.salary").value(250000))
                .andExpect(jsonPath("$.weeklyHours").value(35))
                .andExpect(jsonPath("$.vacationPerYear").value(24))
                .andExpect(jsonPath("$.department").value("ff"))
                .andExpect(jsonPath("$.positions", hasSize(1)))
                .andExpect(jsonPath("$.positions[0]").value("1f"))
                .andReturn().getResponse().getContentAsString();

        Map<String, Object> row = jdbcTemplate.queryForMap("select * from contract");
        long firstId = ((Number) row.get("id")).longValue();
        String firstUuid = JsonPath.read(firstResponse, "$.uuid");
        assertThat(firstUuid).isEqualTo(Long.toHexString(firstId));
        assertThat(row.get("company_id")).isEqualTo(COMPANY_ID);
        assertThat(row.get("record_state")).isEqualTo("CURRENT");
        assertThat(((Number) row.get("department")).longValue()).isEqualTo(255L);
        assertThat(((Number) row.get("position")).longValue()).isEqualTo(31L);
        assertThat(((Number) row.get("salary")).longValue()).isEqualTo(250000L);
        assertThat(row.get("updated_at")).isNull();
        assertThat(row.get("last_action_by")).isNull();

        String minimalBody = "{\"name\":\"Minimal\",\"salary\":100000}";
        mockMvc.perform(post(URL).contentType(MediaType.APPLICATION_JSON).content(minimalBody))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.seqNum").value(2))
                .andExpect(jsonPath("$.weeklyHours").value(40))
                .andExpect(jsonPath("$.vacationPerYear").value(20))
                .andExpect(jsonPath("$.positions", hasSize(0)))
                .andExpect(jsonPath("$.department").value(nullValue()));

        Map<String, Object> second = jdbcTemplate.queryForMap(
                "select * from contract where name = 'Minimal'");
        assertThat(((Number) second.get("id")).longValue()).isEqualTo(firstId + 1);
        assertThat(second.get("position")).isNull();
        assertThat(second.get("department")).isNull();
    }

    @Test
    void getContractsListsCurrentOnly() throws Exception {
        jdbcTemplate.update(INSERT, 1, 1, "First", "d1", 100000, 40, 20, 255, 31, "CURRENT", COMPANY_ID);
        jdbcTemplate.update(INSERT, 2, 2, "Second", "d2", 200000, 40, 20, 255, 31, "CURRENT", COMPANY_ID);
        jdbcTemplate.update(INSERT, 3, 3, "Removed", "d3", 300000, 40, 20, 255, 31, "DELETED", COMPANY_ID);
        jdbcTemplate.update(INSERT, 4, 1, "Other company", "d4", 400000, 40, 20, 255, 31, "CURRENT", 20000);

        mockMvc.perform(get(URL))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[*].name", containsInAnyOrder("First", "Second")));
    }

    @Test
    void getContractByUuidReturnsContract() throws Exception {
        jdbcTemplate.update(INSERT, 255, 1, "Standard", "Full time", 250000, 35, 24, 31, 255,
                "CURRENT", COMPANY_ID);
        jdbcTemplate.update(INSERT, 256, 2, "No position", "Nothing", 150000, 40, 20, 31, null,
                "CURRENT", COMPANY_ID);
        jdbcTemplate.update(INSERT, 257, 3, "Gone", "Removed", 100000, 40, 20, 31, 255,
                "DELETED", COMPANY_ID);

        mockMvc.perform(get(URL + "/ff"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.uuid").value("ff"))
                .andExpect(jsonPath("$.seqNum").value(1))
                .andExpect(jsonPath("$.name").value("Standard"))
                .andExpect(jsonPath("$.description").value("Full time"))
                .andExpect(jsonPath("$.salary").value(250000))
                .andExpect(jsonPath("$.weeklyHours").value(35))
                .andExpect(jsonPath("$.vacationPerYear").value(24))
                .andExpect(jsonPath("$.department").value("1f"))
                .andExpect(jsonPath("$.positions", hasSize(1)))
                .andExpect(jsonPath("$.positions[0]").value("ff"));

        mockMvc.perform(get(URL + "/" + Long.toHexString(256)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.positions", hasSize(0)));

        mockMvc.perform(get(URL + "/ffff")).andExpect(status().isNotFound());
        mockMvc.perform(get(URL + "/" + Long.toHexString(257))).andExpect(status().isNotFound());
    }

    @Test
    void putContractUpdatesFields() throws Exception {
        jdbcTemplate.update(INSERT, 255, 1, "Old name", "Old description", 100000, 40, 20, 255, 255,
                "CURRENT", COMPANY_ID);
        String body = "{\"name\":\"New name\",\"description\":\"New description\",\"salary\":300000,"
                + "\"weeklyHours\":30,\"vacationPerYear\":25,\"department\":\"2a\","
                + "\"positions\":[\"3b\"],\"seqNum\":99}";

        mockMvc.perform(put(URL + "/ff").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.uuid").value("ff"))
                .andExpect(jsonPath("$.seqNum").value(1))
                .andExpect(jsonPath("$.name").value("New name"))
                .andExpect(jsonPath("$.description").value("New description"))
                .andExpect(jsonPath("$.salary").value(300000))
                .andExpect(jsonPath("$.weeklyHours").value(30))
                .andExpect(jsonPath("$.vacationPerYear").value(25))
                .andExpect(jsonPath("$.department").value("2a"))
                .andExpect(jsonPath("$.positions[0]").value("3b"));

        Map<String, Object> row = jdbcTemplate.queryForMap("select * from contract where id = 255");
        assertThat(row.get("name")).isEqualTo("New name");
        assertThat(row.get("description")).isEqualTo("New description");
        assertThat(((Number) row.get("salary")).longValue()).isEqualTo(300000L);
        assertThat(((Number) row.get("weekly_hours")).intValue()).isEqualTo(30);
        assertThat(((Number) row.get("vacation_per_year")).intValue()).isEqualTo(25);
        assertThat(((Number) row.get("department")).longValue()).isEqualTo(42L);
        assertThat(((Number) row.get("position")).longValue()).isEqualTo(59L);
        assertThat(((Number) row.get("seq_num")).intValue()).isEqualTo(1);

        mockMvc.perform(put(URL + "/ffff").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isNotFound());
    }

    @Test
    void deleteContractSoftDeletes() throws Exception {
        jdbcTemplate.update(INSERT, 255, 1, "Standard", "Full time", 250000, 35, 24, 255, 255,
                "CURRENT", COMPANY_ID);

        mockMvc.perform(delete(URL + "/ff")).andExpect(status().isNoContent());

        String state = jdbcTemplate.queryForObject(
                "select record_state from contract where id = 255", String.class);
        assertThat(state).isEqualTo("DELETED");

        mockMvc.perform(get(URL + "/ff")).andExpect(status().isNotFound());
        mockMvc.perform(delete(URL + "/ffff")).andExpect(status().isNotFound());
    }
}
