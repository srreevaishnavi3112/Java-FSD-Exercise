package com.fsd.employeemanagement;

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
class EmployeeControllerTest {

    @Autowired
    MockMvc mvc;

    @Test
    void createEmployee_returns201() throws Exception {
        String body = """
                {"name":"Asha","email":"asha@example.com","department":"IT","designation":"Developer",
                 "salary":55000,"joiningDate":"2024-06-01"}""";
        mvc.perform(post("/api/employees").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.department").value("IT"));
    }

    @Test
    void createEmployee_negativeSalary_returns400() throws Exception {
        String body = """
                {"name":"Ravi","email":"ravi@example.com","department":"HR","designation":"Exec",
                 "salary":-1,"joiningDate":"2024-06-01"}""";
        mvc.perform(post("/api/employees").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isBadRequest());
    }

    @Test
    void getMissingEmployee_returns404() throws Exception {
        mvc.perform(get("/api/employees/9999")).andExpect(status().isNotFound());
    }
}
