package com.example.employee.Repository;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.example.employee.model.Employee;
import com.example.employee.repository.EmployeeRepository;

@DataJpaTest
class EmployeeRepositoryTest {

    @Autowired
    private EmployeeRepository employeeRepository;

    private Employee employee1;
    private Employee employee2;

    @BeforeEach
    void setUp() {
        employee1 = new Employee(0, "John Doe", "Developer", 50000.0);
        employee2 = new Employee(0, "Jane Smith", "Manager", 70000.0);

        employeeRepository.save(employee1);
        employeeRepository.save(employee2);
    }

    @Test
    void testFindByEname_Found() {
        Employee found = employeeRepository.findByEname("John Doe");

        assertThat(found).isNotNull();
        assertThat(found.getEname()).isEqualTo("John Doe");
        assertThat(found.getDepartment()).isEqualTo("Developer");
    }

    @Test
    void testFindByEname_NotFound() {
        Employee found = employeeRepository.findByEname("Non Existent");

        assertThat(found).isNull();
    }
}
