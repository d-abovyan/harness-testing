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
class AddressApiTest {

    private static final String URL = "/api/pl/v1/address";
    private static final String INSERT = "insert into address "
            + "(name, country_code, postal_code, address_details, company_id) values (?, ?, ?, ?, ?)";

    private final MockMvc mockMvc;
    private final JdbcTemplate jdbcTemplate;

    @Autowired
    AddressApiTest(MockMvc mockMvc, JdbcTemplate jdbcTemplate) {
        this.mockMvc = mockMvc;
        this.jdbcTemplate = jdbcTemplate;
    }

    @BeforeEach
    void clearAddresses() {
        jdbcTemplate.update("delete from address");
    }

    @AfterEach
    void clearAddressesAfter() {
        jdbcTemplate.update("delete from address");
    }

    private long insert(String name, String details, int companyId) {
        jdbcTemplate.update(INSERT, name, "ARM", "0010", details, companyId);
        return jdbcTemplate.queryForObject("select max(id) from address", Long.class);
    }

    @Test
    void postAddressCreatesRow() throws Exception {
        String body = "{\"uuid\":\"ffff\",\"name\":\"Yerevan\",\"countryCode\":\"ARM\","
                + "\"postalCode\":\"0010\",\"addressDetails\":\"Street 1, flat 2\"}";

        String firstResponse = mockMvc.perform(
                        post(URL).contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Yerevan"))
                .andExpect(jsonPath("$.countryCode").value("ARM"))
                .andExpect(jsonPath("$.postalCode").value("0010"))
                .andExpect(jsonPath("$.addressDetails").value("Street 1, flat 2"))
                .andReturn().getResponse().getContentAsString();

        Map<String, Object> row = jdbcTemplate.queryForMap("select * from address");
        long firstId = ((Number) row.get("id")).longValue();
        String firstUuid = JsonPath.read(firstResponse, "$.uuid");
        assertThat(firstUuid).isEqualTo(Long.toHexString(firstId)).isNotEqualTo("ffff");
        assertThat(row.get("company_id")).isEqualTo(COMPANY_ID);

        mockMvc.perform(post(URL).contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isOk());
        Long maxId = jdbcTemplate.queryForObject("select max(id) from address", Long.class);
        assertThat(maxId).isGreaterThan(firstId);
    }

    @Test
    void getAddressesListsCompanyRowsOnly() throws Exception {
        insert("First", "d1", COMPANY_ID);
        insert("Second", "d2", COMPANY_ID);
        insert("Other company", "d3", 20000);

        mockMvc.perform(get(URL))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[*].name", containsInAnyOrder("First", "Second")));
    }

    @Test
    void getAddressByUuidReturnsAddress() throws Exception {
        long id = insert("Yerevan", "Street 1", COMPANY_ID);
        long otherId = insert("Elsewhere", "Street 2", 20000);

        mockMvc.perform(get(URL + "/" + Long.toHexString(id)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.uuid").value(Long.toHexString(id)))
                .andExpect(jsonPath("$.name").value("Yerevan"))
                .andExpect(jsonPath("$.countryCode").value("ARM"))
                .andExpect(jsonPath("$.postalCode").value("0010"))
                .andExpect(jsonPath("$.addressDetails").value("Street 1"));

        mockMvc.perform(get(URL + "/" + Long.toHexString(otherId))).andExpect(status().isNotFound());
        mockMvc.perform(get(URL + "/ffffff")).andExpect(status().isNotFound());
    }

    @Test
    void putAddressUpdatesFields() throws Exception {
        long id = insert("Old name", "Old details", COMPANY_ID);
        long otherId = insert("Other name", "Other details", 20000);
        String uuid = Long.toHexString(id);
        String body = "{\"uuid\":\"ffff\",\"name\":\"New name\",\"countryCode\":\"GEO\","
                + "\"postalCode\":\"0105\",\"addressDetails\":\"New details\"}";

        mockMvc.perform(put(URL + "/" + uuid).contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.uuid").value(uuid))
                .andExpect(jsonPath("$.name").value("New name"))
                .andExpect(jsonPath("$.countryCode").value("GEO"))
                .andExpect(jsonPath("$.postalCode").value("0105"))
                .andExpect(jsonPath("$.addressDetails").value("New details"));

        Map<String, Object> row = jdbcTemplate.queryForMap("select * from address where id = ?", id);
        assertThat(row.get("name")).isEqualTo("New name");
        assertThat(row.get("country_code")).isEqualTo("GEO");
        assertThat(row.get("company_id")).isEqualTo(COMPANY_ID);

        mockMvc.perform(put(URL + "/ffffff").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isNotFound());
        mockMvc.perform(put(URL + "/" + Long.toHexString(otherId))
                        .contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isNotFound());
        assertThat(jdbcTemplate.queryForObject(
                "select name from address where id = ?", String.class, otherId)).isEqualTo("Other name");
    }

    @Test
    void deleteAddressRemovesRow() throws Exception {
        long id = insert("Yerevan", "Street 1", COMPANY_ID);
        long otherId = insert("Elsewhere", "Street 2", 20000);
        String uuid = Long.toHexString(id);

        mockMvc.perform(delete(URL + "/" + Long.toHexString(otherId))).andExpect(status().isNotFound());
        assertThat(jdbcTemplate.queryForObject(
                "select count(*) from address where id = ?", Integer.class, otherId)).isEqualTo(1);

        mockMvc.perform(delete(URL + "/" + uuid)).andExpect(status().isNoContent());

        Integer count = jdbcTemplate.queryForObject(
                "select count(*) from address where id = ?", Integer.class, id);
        assertThat(count).isZero();

        mockMvc.perform(get(URL + "/" + uuid)).andExpect(status().isNotFound());
        mockMvc.perform(delete(URL + "/" + uuid)).andExpect(status().isNotFound());
    }
}
