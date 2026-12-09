package com.erp;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.hamcrest.Matchers.closeTo;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
class ErpApiTests {

    @Autowired
    private WebApplicationContext context;

    private MockMvc mvc;

    @BeforeEach
    void setUp() {
        mvc = MockMvcBuilders.webAppContextSetup(context).build();
    }

    private ResultActions postJson(String url, String json) throws Exception {
        return mvc.perform(post(url).contentType(MediaType.APPLICATION_JSON).content(json));
    }

    @Test
    void employeesCanBeCreatedAndListed() throws Exception {
        postJson("/erp/employees", """
                {"name": "Nadia Rahman", "email": "nadia@example.com", "position": "Analyst", "salary": 50000}
                """).andExpect(status().isCreated()).andExpect(jsonPath("$.id").exists());
        mvc.perform(get("/erp/employees"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[*].name", hasItem("Nadia Rahman")));
    }

    @Test
    void invalidEmployeeIsRejectedWithFieldErrors() throws Exception {
        postJson("/erp/employees", """
                {"name": "", "email": "not-an-email", "salary": -1}
                """)
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.name").exists())
                .andExpect(jsonPath("$.errors.email").exists())
                .andExpect(jsonPath("$.errors.salary").exists());
    }

    @Test
    void payrollTotalIsComputedByTheServer() throws Exception {
        postJson("/erp/payroll", """
                {"employeeName": "Nadia Rahman", "basicSalary": 50000, "bonus": 5000, "totalSalary": 1}
                """)
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.totalSalary", closeTo(55000.0, 0.001), Double.class));
        postJson("/erp/payroll", """
                {"employeeName": "Imran Hossain", "basicSalary": 42000}
                """)
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.totalSalary", closeTo(42000.0, 0.001), Double.class));
    }

    @Test
    void departmentsAttendanceAndProjectsHaveEndpoints() throws Exception {
        postJson("/erp/departments", """
                {"name": "Finance", "location": "Dhaka"}
                """).andExpect(status().isCreated());
        postJson("/erp/attendance", """
                {"employeeName": "Nadia Rahman", "date": "2026-12-01", "status": "PRESENT"}
                """).andExpect(status().isCreated()).andExpect(jsonPath("$.date").value("2026-12-01"));
        postJson("/erp/projects", """
                {"projectName": "Payroll audit", "manager": "Nadia Rahman", "deadline": "2027-03-31"}
                """).andExpect(status().isCreated());
        mvc.perform(get("/erp/departments")).andExpect(status().isOk()).andExpect(jsonPath("$[*].name", hasItem("Finance")));
        mvc.perform(get("/erp/attendance")).andExpect(status().isOk());
        mvc.perform(get("/erp/projects")).andExpect(status().isOk());
    }

    @Test
    void badDateIsReportedAsABadRequest() throws Exception {
        postJson("/erp/attendance", """
                {"employeeName": "Nadia Rahman", "date": "01/12/2026", "status": "PRESENT"}
                """).andExpect(status().isBadRequest());
    }

    @Test
    void payrollAmountsWithMoreThanTwoDecimalsAreRejected() throws Exception {
        // 10.004 + 10.004 would be computed as 20.008 but stored as 10.00 + 10.00 = 20.01.
        postJson("/erp/payroll", """
                {"employeeName": "Imran Hossain", "basicSalary": 10.004, "bonus": 10.004}
                """)
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.basicSalary").exists())
                .andExpect(jsonPath("$.errors.bonus").exists());
    }

    @Test
    void createRequestsCannotOverwriteExistingRecords() throws Exception {
        String body = postJson("/erp/departments", """
                {"name": "Operations", "location": "Chattogram"}
                """).andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();
        Number id = com.jayway.jsonpath.JsonPath.read(body, "$.id");
        postJson("/erp/departments", """
                {"id": %d, "name": "Renamed", "location": "Nowhere"}
                """.formatted(id.longValue()))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(org.hamcrest.Matchers.not(id.intValue())));
        mvc.perform(get("/erp/departments"))
                .andExpect(jsonPath("$[*].name", hasItem("Operations")))
                .andExpect(jsonPath("$[*].name", hasItem("Renamed")));
    }
}

