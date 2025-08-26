package com.example.employee.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.employee.exception.RequestNotFoundException;
import com.example.employee.model.Employee;
import com.example.employee.repository.EmployeeRepository;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public Employee getEmployeeById(int id) {
        return employeeRepository.findById(id).orElseThrow(() -> new RequestNotFoundException("Id not found"));
    }

    public List<Employee> getEmployees() {
        return employeeRepository.findAll();
    }

    public Employee createEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    public Employee updateEmployee(int id, Employee employee) {

        Employee existEmployee = employeeRepository.findById(id).orElseThrow(() -> new RequestNotFoundException("Id not found"));

        if (employee.getEname() != null) {
            existEmployee.setEname(employee.getEname());
        }
        if (employee.getSalary() != null) {
            existEmployee.setSalary(employee.getSalary());
        }
        if (employee.getDepartment() != null) {
            existEmployee.setDepartment(employee.getDepartment());
        }

        return employeeRepository.save(existEmployee);
    }

    public String deleteEmployee(int id) {
        employeeRepository.deleteById(id);
        return "Deleted Employee with id : " + id;
    }

    public Employee findByName(String employee){
        return employeeRepository.findByEname(employee);
    }
}
