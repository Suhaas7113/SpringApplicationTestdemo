package com.example.employee.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.MockitoAnnotations;

import com.example.employee.exception.RequestNotFoundException;
import com.example.employee.model.Employee;
import com.example.employee.repository.EmployeeRepository;
import com.example.employee.service.EmployeeService;

class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeService employeeService;

    private Employee employee1;
    private Employee employee2;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        employee1 = new Employee(1, "John Doe", "Developer", 50000.0);
        employee2 = new Employee(2, "Jane Smith", "Manager", 70000.0);
    }

    @Test
    void testGetEmployeeById_Found() {
        when(employeeRepository.findById(1)).thenReturn(Optional.of(employee1));

        Employee result = employeeService.getEmployeeById(1);

        assertNotNull(result);
        assertEquals("John Doe", result.getEname());
        verify(employeeRepository, times(1)).findById(1);
    }

    @Test
    void testGetEmployeeById_NotFound() {
        when(employeeRepository.findById(99)).thenReturn(Optional.empty());

        assertThrows(RequestNotFoundException.class, () -> employeeService.getEmployeeById(99));
        verify(employeeRepository, times(1)).findById(99);
    }

    @Test
    void testGetEmployees() {
        when(employeeRepository.findAll()).thenReturn(Arrays.asList(employee1, employee2));

        List<Employee> employees = employeeService.getEmployees();

        assertEquals(2, employees.size());
        assertEquals("Jane Smith", employees.get(1).getEname());
        verify(employeeRepository, times(1)).findAll();
    }

    @Test
    void testCreateEmployee() {
        when(employeeRepository.save(any(Employee.class))).thenReturn(employee1);

        Employee result = employeeService.createEmployee(employee1);

        assertEquals("John Doe", result.getEname());
        verify(employeeRepository, times(1)).save(employee1);
    }

    @Test
    void testUpdateEmployee() {
        when(employeeRepository.findById(1)).thenReturn(Optional.of(employee1));
        when(employeeRepository.save(any(Employee.class))).thenReturn(employee1);

        Employee updates = new Employee(1, "John Updated", "Lead Developer", 60000.0);
        Employee result = employeeService.updateEmployee(1, updates);

        assertEquals("John Updated", result.getEname());
        assertEquals("Lead Developer", result.getDepartment());
        assertEquals(60000.0, result.getSalary());

        verify(employeeRepository, times(1)).findById(1);
        verify(employeeRepository, times(1)).save(employee1);
    }

    @Test
    void testUpdateEmployee_NotFound() {
        when(employeeRepository.findById(100)).thenReturn(Optional.empty());

        assertThrows(RequestNotFoundException.class, () -> employeeService.updateEmployee(100, employee2));
        verify(employeeRepository, times(1)).findById(100);
    }

    @Test
    void testDeleteEmployee() {
        doNothing().when(employeeRepository).deleteById(1);

        String result = employeeService.deleteEmployee(1);

        assertEquals("Deleted Employee with id : 1", result);
        verify(employeeRepository, times(1)).deleteById(1);
    }

    @Test
    void testFindByName_Found() {
        when(employeeRepository.findByEname("John Doe")).thenReturn(employee1);

        Employee result = employeeService.findByName("John Doe");

        assertNotNull(result);
        assertEquals("Developer", result.getDepartment());
        verify(employeeRepository, times(1)).findByEname("John Doe");
    }

    @Test
    void testFindByName_NotFound() {
        when(employeeRepository.findByEname("Ghost")).thenReturn(null);

        Employee result = employeeService.findByName("Ghost");

        assertEquals(null, result); // expecting null if not found
        verify(employeeRepository, times(1)).findByEname("Ghost");
    }
}
