package com.example.employee.Controller;

import java.util.Arrays;
import java.util.List;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.example.employee.controller.EmployeeController;
import com.example.employee.model.Employee;
import com.example.employee.service.EmployeeService;
import com.fasterxml.jackson.databind.ObjectMapper;

@WebMvcTest(EmployeeController.class)
class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private EmployeeService employeeService;

    @Autowired
    private ObjectMapper objectMapper;

    private Employee employee1;
    private Employee employee2;

    @BeforeEach
    void setUp() {
        employee1 = new Employee(1, "John Doe", "Developer", 50000.0);
        employee2 = new Employee(2, "Jane Smith", "Manager", 70000.0);
    }

    @Test
    void testGetEmployeeById() throws Exception {
        Mockito.when(employeeService.getEmployeeById(1)).thenReturn(employee1);

        mockMvc.perform(get("/employee/get/{id}", 1))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.eid", is(employee1.getEid())))
                .andExpect(jsonPath("$.ename", is(employee1.getEname())))
                .andExpect(jsonPath("$.department", is(employee1.getDepartment())))
                .andExpect(jsonPath("$.salary", is(employee1.getSalary())));
    }

    @Test
    void testGetAllEmployees() throws Exception {
        List<Employee> employees = Arrays.asList(employee1, employee2);
        Mockito.when(employeeService.getEmployees()).thenReturn(employees);

        mockMvc.perform(get("/employee/getAll"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].eid", is(employee1.getEid())))
                .andExpect(jsonPath("$[0].ename", is(employee1.getEname())))
                .andExpect(jsonPath("$[1].eid", is(employee2.getEid())))
                .andExpect(jsonPath("$[1].ename", is(employee2.getEname())));
    }

    @Test
    void testGetEmployeeByName() throws Exception {
        Mockito.when(employeeService.findByName("John Doe")).thenReturn(employee1);

        mockMvc.perform(get("/employee/getbyName/{name}", "John Doe"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.eid", is(employee1.getEid())))
                .andExpect(jsonPath("$.ename", is(employee1.getEname())))
                .andExpect(jsonPath("$.department", is(employee1.getDepartment())))
                .andExpect(jsonPath("$.salary", is(employee1.getSalary())));
    }

    @Test
    void testCreateEmployee() throws Exception {
        Mockito.when(employeeService.createEmployee(any(Employee.class))).thenReturn(employee1);

        mockMvc.perform(post("/employee/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(employee1)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.eid", is(employee1.getEid())))
                .andExpect(jsonPath("$.ename", is(employee1.getEname())))
                .andExpect(jsonPath("$.department", is(employee1.getDepartment())))
                .andExpect(jsonPath("$.salary", is(employee1.getSalary())));
    }

    @Test
    void testUpdateEmployee() throws Exception {
        Employee updated = new Employee(1, "John Updated", "Lead Developer", 60000.0);
        Mockito.when(employeeService.updateEmployee(eq(1), any(Employee.class))).thenReturn(updated);

        mockMvc.perform(put("/employee/update/{id}", 1)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updated)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.eid", is(updated.getEid())))
                .andExpect(jsonPath("$.ename", is(updated.getEname())))
                .andExpect(jsonPath("$.department", is(updated.getDepartment())))
                .andExpect(jsonPath("$.salary", is(updated.getSalary())));
    }

    @Test
    void testDeleteEmployee() throws Exception {
        Mockito.when(employeeService.deleteEmployee(1)).thenReturn("Employee deleted successfully");

        mockMvc.perform(delete("/employee/delete/{id}", 1))
                .andExpect(status().isOk())
                .andExpect(content().string("Employee deleted successfully"));
    }
}
