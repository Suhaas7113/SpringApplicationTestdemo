package com.example.employee.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.employee.model.Employee;
import com.example.employee.service.EmployeeService;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/get/{id}")
    public ResponseEntity<Employee> getEmployee(@PathVariable int id){
        Employee result = employeeService.getEmployeeById(id);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<Employee>> getEmployee(){
        List<Employee> result = employeeService.getEmployees();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/getbyName/{name}")
    public ResponseEntity<Employee> getByName(@PathVariable String name){
        Employee result = employeeService.findByName(name);
        return ResponseEntity.ok(result);
    }

    @PostMapping("create")
    public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee){
        Employee result = employeeService.createEmployee(employee);
        return ResponseEntity.ok(result);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable int id,@RequestBody Employee employee){
        Employee result = employeeService.updateEmployee(id, employee);
        return ResponseEntity.ok(result);
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable int id){
        String result = employeeService.deleteEmployee(id);
        return ResponseEntity.ok(result);
    }
    
}
