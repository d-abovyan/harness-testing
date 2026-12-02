package com.accounting.pl.api;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("in-memory")
class SwaggerEnabledApiTest {

    private final MockMvc mockMvc;

    @Autowired
    SwaggerEnabledApiTest(MockMvc mockMvc) {
        this.mockMvc = mockMvc;
    }

    @Test
    void apiDocsDescribePlApi() throws Exception {
        mockMvc.perform(get("/v3/api-docs"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.info.title").value("PL API"))
                .andExpect(jsonPath("$.info.version").value("v1"))
                .andExpect(jsonPath("$.paths['/api/pl/v1/position']").exists())
                .andExpect(jsonPath("$.paths['/api/pl/v1/position/{uuid}']").exists())
                .andExpect(jsonPath("$.paths['/api/pl/v1/department']").exists())
                .andExpect(jsonPath("$.paths['/api/pl/v1/department/{uuid}']").exists())
                .andExpect(jsonPath("$.paths['/api/pl/v1/contract']").exists())
                .andExpect(jsonPath("$.paths['/api/pl/v1/contract/{uuid}']").exists())
                .andExpect(jsonPath("$.paths['/api/pl/v1/employee']").exists())
                .andExpect(jsonPath("$.paths['/api/pl/v1/employee/{uuid}']").exists())
                .andExpect(jsonPath("$.paths['/api/pl/v1/address']").exists())
                .andExpect(jsonPath("$.paths['/api/pl/v1/address/{uuid}']").exists())
                .andExpect(jsonPath("$.paths['/api/pl/v1/address/city']").doesNotExist())
                .andExpect(jsonPath("$.paths['/api/pl/v1/city']").doesNotExist())
                .andExpect(jsonPath("$.paths['/api/dummy']").exists());
    }

    @Test
    void swaggerUiRedirectsToIndex() throws Exception {
        String location = mockMvc.perform(get("/swagger-ui.html"))
                .andExpect(status().is3xxRedirection())
                .andReturn()
                .getResponse()
                .getHeader(HttpHeaders.LOCATION);

        assertThat(location).endsWith("/swagger-ui/index.html");
    }

    @Test
    void swaggerUiIndexIsServed() throws Exception {
        mockMvc.perform(get("/swagger-ui/index.html"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.TEXT_HTML));
    }
}
