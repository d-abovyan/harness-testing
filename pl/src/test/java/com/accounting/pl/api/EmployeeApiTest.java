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
import java.time.LocalDate;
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
class EmployeeApiTest {

    private static final String URL = "/api/pl/v1/employee";
    private static final String INSERT = "insert into employee "
            + "(id, seq_num, first_name, last_name, middle_name, phone_number, email, payment, "
            + "registration_address, current_address, contract, start_date, end_date, record_state, "
            + "company_id) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    private final MockMvc mockMvc;
    private final JdbcTemplate jdbcTemplate;

    @Autowired
    EmployeeApiTest(MockMvc mockMvc, JdbcTemplate jdbcTemplate) {
        this.mockMvc = mockMvc;
        this.jdbcTemplate = jdbcTemplate;
    }

    @BeforeEach
    void clearEmployees() {
        jdbcTemplate.update("delete from employee");
    }

    @AfterEach
    void clearEmployeesAfter() {
        jdbcTemplate.update("delete from employee");
    }

    @Test
    void postEmployeeCreatesRow() throws Exception {
        String body = "{\"firstName\":\"Ann\",\"lastName\":\"Lee\",\"middleName\":\"K\","
                + "\"phoneNumber\":\"+37400000000\",\"email\":\"ann@example.com\",\"payment\":\"BANK\","
                + "\"registrationAddress\":\"ff\",\"currentAddress\":\"1f\",\"contract\":\"2a\","
                + "\"startDate\":\"2026-01-15\",\"endDate\":\"2026-12-31\"}";

        String firstResponse = mockMvc.perform(
                        post(URL).contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.seqNum").value(1))
                .andExpect(jsonPath("$.firstName").value("Ann"))
                .andExpect(jsonPath("$.lastName").value("Lee"))
                .andExpect(jsonPath("$.middleName").value("K"))
                .andExpect(jsonPath("$.phoneNumber").value("+37400000000"))
                .andExpect(jsonPath("$.email").value("ann@example.com"))
                .andExpect(jsonPath("$.payment").value("BANK"))
                .andExpect(jsonPath("$.registrationAddress").value("ff"))
                .andExpect(jsonPath("$.currentAddress").value("1f"))
                .andExpect(jsonPath("$.contract").value("2a"))
                .andExpect(jsonPath("$.startDate").value("2026-01-15"))
                .andExpect(jsonPath("$.endDate").value("2026-12-31"))
                .andReturn().getResponse().getContentAsString();

        Map<String, Object> row = jdbcTemplate.queryForMap("select * from employee");
        long firstId = ((Number) row.get("id")).longValue();
        String firstUuid = JsonPath.read(firstResponse, "$.uuid");
        assertThat(firstUuid).isEqualTo(Long.toHexString(firstId));
        assertThat(row.get("company_id")).isEqualTo(COMPANY_ID);
        assertThat(row.get("record_state")).isEqualTo("CURRENT");
        assertThat(row.get("payment")).isEqualTo("BANK");
        assertThat(((Number) row.get("registration_address")).longValue()).isEqualTo(255L);
        assertThat(((Number) row.get("current_address")).longValue()).isEqualTo(31L);
        assertThat(((Number) row.get("contract")).longValue()).isEqualTo(42L);
        assertThat(row.get("start_date").toString()).isEqualTo("2026-01-15");
        assertThat(row.get("end_date").toString()).isEqualTo("2026-12-31");
        assertThat(row.get("updated_at")).isNull();
        assertThat(row.get("last_action_by")).isNull();

        String minimalBody = "{\"firstName\":\"Bob\",\"lastName\":\"Ray\",\"contract\":\"2a\","
                + "\"startDate\":\"2026-02-01\"}";
        mockMvc.perform(post(URL).contentType(MediaType.APPLICATION_JSON).content(minimalBody))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.seqNum").value(2))
                .andExpect(jsonPath("$.payment").value("CASH"))
                .andExpect(jsonPath("$.middleName").value(nullValue()))
                .andExpect(jsonPath("$.phoneNumber").value(nullValue()))
                .andExpect(jsonPath("$.email").value(nullValue()))
                .andExpect(jsonPath("$.registrationAddress").value(nullValue()))
                .andExpect(jsonPath("$.currentAddress").value(nullValue()))
                .andExpect(jsonPath("$.endDate").value(nullValue()));

        Map<String, Object> second = jdbcTemplate.queryForMap(
                "select * from employee where first_name = 'Bob'");
        assertThat(((Number) second.get("id")).longValue()).isEqualTo(firstId + 1);
        assertThat(second.get("payment")).isEqualTo("CASH");
        assertThat(second.get("middle_name")).isNull();
        assertThat(second.get("phone_number")).isNull();
        assertThat(second.get("email")).isNull();
        assertThat(second.get("registration_address")).isNull();
        assertThat(second.get("current_address")).isNull();
        assertThat(second.get("end_date")).isNull();
    }

    @Test
    void getEmployeesListsCurrentOnly() throws Exception {
        LocalDate start = LocalDate.of(2026, 1, 15);
        jdbcTemplate.update(INSERT, 1, 1, "First", "One", null, null, null, "CASH", null, null, 42,
                start, null, "CURRENT", COMPANY_ID);
        jdbcTemplate.update(INSERT, 2, 2, "Second", "Two", null, null, null, "CASH", null, null, 42,
                start, null, "CURRENT", COMPANY_ID);
        jdbcTemplate.update(INSERT, 3, 3, "Removed", "Three", null, null, null, "CASH", null, null, 42,
                start, null, "DELETED", COMPANY_ID);
        jdbcTemplate.update(INSERT, 4, 1, "Other", "Four", null, null, null, "CASH", null, null, 42,
                start, null, "CURRENT", 20000);

        mockMvc.perform(get(URL))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[*].firstName", containsInAnyOrder("First", "Second")));
    }

    @Test
    void getEmployeeByUuidReturnsEmployee() throws Exception {
        jdbcTemplate.update(INSERT, 255, 1, "Ann", "Lee", "K", "+37400000000", "ann@example.com",
                "BANK", 31, 255, 42, LocalDate.of(2026, 1, 15), LocalDate.of(2026, 12, 31),
                "CURRENT", COMPANY_ID);
        jdbcTemplate.update(INSERT, 256, 2, "Bob", "Ray", null, null, null, "CASH", null, null, 42,
                LocalDate.of(2026, 2, 1), null, "CURRENT", COMPANY_ID);
        jdbcTemplate.update(INSERT, 257, 3, "Gone", "Away", null, null, null, "CASH", null, null, 42,
                LocalDate.of(2026, 2, 1), null, "DELETED", COMPANY_ID);

        mockMvc.perform(get(URL + "/ff"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.uuid").value("ff"))
                .andExpect(jsonPath("$.seqNum").value(1))
                .andExpect(jsonPath("$.firstName").value("Ann"))
                .andExpect(jsonPath("$.lastName").value("Lee"))
                .andExpect(jsonPath("$.middleName").value("K"))
                .andExpect(jsonPath("$.phoneNumber").value("+37400000000"))
                .andExpect(jsonPath("$.email").value("ann@example.com"))
                .andExpect(jsonPath("$.payment").value("BANK"))
                .andExpect(jsonPath("$.registrationAddress").value("1f"))
                .andExpect(jsonPath("$.currentAddress").value("ff"))
                .andExpect(jsonPath("$.contract").value("2a"))
                .andExpect(jsonPath("$.startDate").value("2026-01-15"))
                .andExpect(jsonPath("$.endDate").value("2026-12-31"));

        mockMvc.perform(get(URL + "/" + Long.toHexString(256)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.payment").value("CASH"))
                .andExpect(jsonPath("$.middleName").value(nullValue()))
                .andExpect(jsonPath("$.phoneNumber").value(nullValue()))
                .andExpect(jsonPath("$.email").value(nullValue()))
                .andExpect(jsonPath("$.registrationAddress").value(nullValue()))
                .andExpect(jsonPath("$.currentAddress").value(nullValue()))
                .andExpect(jsonPath("$.endDate").value(nullValue()));

        mockMvc.perform(get(URL + "/ffff")).andExpect(status().isNotFound());
        mockMvc.perform(get(URL + "/" + Long.toHexString(257))).andExpect(status().isNotFound());
    }

    @Test
    void putEmployeeUpdatesFields() throws Exception {
        jdbcTemplate.update(INSERT, 255, 1, "Old", "Name", "O", "+37411111111", "old@example.com",
                "BANK", 255, 255, 42, LocalDate.of(2025, 1, 1), LocalDate.of(2025, 12, 31),
                "CURRENT", COMPANY_ID);
        String body = "{\"firstName\":\"New\",\"lastName\":\"Person\",\"middleName\":\"N\","
                + "\"phoneNumber\":\"+37422222222\",\"email\":\"new@example.com\",\"payment\":\"CASH\","
                + "\"registrationAddress\":\"3b\",\"currentAddress\":\"4c\",\"contract\":\"5d\","
                + "\"startDate\":\"2026-03-01\",\"endDate\":\"2026-09-30\",\"seqNum\":99}";

        mockMvc.perform(put(URL + "/ff").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.uuid").value("ff"))
                .andExpect(jsonPath("$.seqNum").value(1))
                .andExpect(jsonPath("$.firstName").value("New"))
                .andExpect(jsonPath("$.lastName").value("Person"))
                .andExpect(jsonPath("$.middleName").value("N"))
                .andExpect(jsonPath("$.phoneNumber").value("+37422222222"))
                .andExpect(jsonPath("$.email").value("new@example.com"))
                .andExpect(jsonPath("$.payment").value("CASH"))
                .andExpect(jsonPath("$.registrationAddress").value("3b"))
                .andExpect(jsonPath("$.currentAddress").value("4c"))
                .andExpect(jsonPath("$.contract").value("5d"))
                .andExpect(jsonPath("$.startDate").value("2026-03-01"))
                .andExpect(jsonPath("$.endDate").value("2026-09-30"));

        Map<String, Object> row = jdbcTemplate.queryForMap("select * from employee where id = 255");
        assertThat(row.get("first_name")).isEqualTo("New");
        assertThat(row.get("last_name")).isEqualTo("Person");
        assertThat(row.get("middle_name")).isEqualTo("N");
        assertThat(row.get("phone_number")).isEqualTo("+37422222222");
        assertThat(row.get("email")).isEqualTo("new@example.com");
        assertThat(row.get("payment")).isEqualTo("CASH");
        assertThat(((Number) row.get("registration_address")).longValue()).isEqualTo(59L);
        assertThat(((Number) row.get("current_address")).longValue()).isEqualTo(76L);
        assertThat(((Number) row.get("contract")).longValue()).isEqualTo(93L);
        assertThat(row.get("start_date").toString()).isEqualTo("2026-03-01");
        assertThat(row.get("end_date").toString()).isEqualTo("2026-09-30");
        assertThat(((Number) row.get("seq_num")).intValue()).isEqualTo(1);

        String noPaymentBody = "{\"firstName\":\"New\",\"lastName\":\"Person\",\"contract\":\"5d\","
                + "\"startDate\":\"2026-03-01\"}";
        mockMvc.perform(put(URL + "/ff").contentType(MediaType.APPLICATION_JSON).content(noPaymentBody))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.payment").value("CASH"));

        mockMvc.perform(put(URL + "/ffff").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isNotFound());
    }

    @Test
    void deleteEmployeeSoftDeletes() throws Exception {
        jdbcTemplate.update(INSERT, 255, 1, "Ann", "Lee", null, null, null, "CASH", null, null, 42,
                LocalDate.of(2026, 1, 15), null, "CURRENT", COMPANY_ID);

        mockMvc.perform(delete(URL + "/ff")).andExpect(status().isNoContent());

        String state = jdbcTemplate.queryForObject(
                "select record_state from employee where id = 255", String.class);
        assertThat(state).isEqualTo("DELETED");

        mockMvc.perform(get(URL + "/ff")).andExpect(status().isNotFound());
        mockMvc.perform(delete(URL + "/ffff")).andExpect(status().isNotFound());
    }
}
