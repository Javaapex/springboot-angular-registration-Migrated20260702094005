package com.wissensalt.test.sar;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class GeneratedMockMvcFunctionalTest {
    @Autowired
    MockMvc mockMvc;

    @Test
    void testget() throws Exception {
        mockMvc.perform(get("/")).andExpect(status().is2xxSuccessful());
    }
    @Test
    void testpostauthlogout() throws Exception {
        mockMvc.perform(post("/auth/logout")
            .contentType(org.springframework.http.MediaType.APPLICATION_FORM_URLENCODED)
            .content(""))
            .andExpect(status().is2xxSuccessful());
    }
    @Test
    void testpostauthlogin() throws Exception {
        mockMvc.perform(post("/auth/login")
            .contentType(org.springframework.http.MediaType.APPLICATION_FORM_URLENCODED)
            .content(""))
            .andExpect(status().is2xxSuccessful());
    }
}
