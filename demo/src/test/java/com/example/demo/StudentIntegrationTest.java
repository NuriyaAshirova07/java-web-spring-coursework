// Outlook ilə müəllimə göndərilmə tarixi: 18.12.2026
package com.example.demo;

import com.example.demo.student.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class StudentIntegrationTest {
    @Autowired MockMvc mvc;
    @Autowired StudentRepository repository;

    @BeforeEach
    void clean() { repository.deleteAll(); }

    @Test
    void crudAndPage() throws Exception {
        MvcResult created = mvc.perform(post("/api/students").contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"Leyla\",\"email\":\"leyla@example.com\"}"))
                .andExpect(status().isCreated()).andExpect(jsonPath("$.name").value("Leyla"))
                .andReturn();
        String location = created.getResponse().getHeader("Location");
        mvc.perform(get(location)).andExpect(status().isOk()).andExpect(jsonPath("$.email").value("leyla@example.com"));
        mvc.perform(put(location).contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"Aysel\",\"email\":\"aysel@example.com\"}"))
                .andExpect(status().isOk()).andExpect(jsonPath("$.name").value("Aysel"));
        mvc.perform(get("/students")).andExpect(status().isOk()).andExpect(content().string(org.hamcrest.Matchers.containsString("Aysel")));
        mvc.perform(get("/api/students")).andExpect(status().isOk()).andExpect(jsonPath("$.length()").value(1));
        mvc.perform(delete(location)).andExpect(status().isNoContent());
        mvc.perform(get(location)).andExpect(status().isNotFound());
    }

    @Test
    void invalidStudentIsRejected() throws Exception {
        mvc.perform(post("/api/students").contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"\",\"email\":\"invalid\"}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void homeAndHealth() throws Exception {
        mvc.perform(get("/home").param("name", "Leyla")).andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Salam, ")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Leyla")));
        mvc.perform(get("/actuator/health")).andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"));
    }

    @Test
    void openApiHidesHtmlRoutes() throws Exception {
        mvc.perform(get("/v3/api-docs")).andExpect(status().isOk())
                .andExpect(jsonPath("$.paths['/api/hello']").exists())
                .andExpect(jsonPath("$.paths['/api/hello/second']").exists())
                .andExpect(jsonPath("$.paths['/api/students']").exists())
                .andExpect(jsonPath("$.paths['/home']").doesNotExist())
                .andExpect(jsonPath("$.paths['/students']").doesNotExist());
    }
}