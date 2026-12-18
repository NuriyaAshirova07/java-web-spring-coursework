// Outlook ilə müəllimə göndərilmə tarixi: 18.12.2026
package com.example.demo.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(HelloController.class)
class HelloControllerTest {
    @Autowired MockMvc mvc;

    @Test
    void defaultGreeting() throws Exception {
        mvc.perform(get("/api/hello")).andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Hello, World!"));
    }

    @Test
    void namedGreeting() throws Exception {
        mvc.perform(get("/api/hello").param("name", "Leyla")).andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Hello, Leyla!"));
    }

    @Test
    void welcomeBack() throws Exception {
        mvc.perform(get("/api/hello/second").param("name", "Leyla")).andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Welcome back, Leyla!"));
    }
}