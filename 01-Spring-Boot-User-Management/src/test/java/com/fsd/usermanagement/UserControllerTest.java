package com.fsd.usermanagement;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class UserControllerTest {

    @Autowired
    MockMvc mvc;

    @Test
    void createUser_returns201() throws Exception {
        String body = """
                {"name":"Vaishu","email":"vaishu@example.com","phone":"9876543210","role":"ADMIN"}""";
        mvc.perform(post("/api/users").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.email").value("vaishu@example.com"));
    }

    @Test
    void createUser_invalidEmail_returns400() throws Exception {
        String body = """
                {"name":"X","email":"bad","phone":"9876543210","role":"USER"}""";
        mvc.perform(post("/api/users").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isBadRequest());
    }

    @Test
    void getMissingUser_returns404() throws Exception {
        mvc.perform(get("/api/users/9999")).andExpect(status().isNotFound());
    }
}
