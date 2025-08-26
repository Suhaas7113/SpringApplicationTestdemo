package com.example.employee.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Employee {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int eid;
    private String ename;
    private String department;
    private Double salary;

    public int getEid() {
        return eid;
    }
    public void setEid(int eid) {
        this.eid = eid;
    }
    public String getEname() {
        return ename;
    }
    public void setEname(String ename) {
        this.ename = ename;
    }
    public String getDepartment() {
        return department;
    }
    public void setDepartment(String department) {
        this.department = department;
    }
    public Double getSalary() {
        return salary;
    }
    public Employee() {
    }
    public Employee(int eid, String ename, String department, Double salary) {
        this.eid = eid;
        this.ename = ename;
        this.department = department;
        this.salary = salary;
    }
    public void setSalary(Double salary) {
        this.salary = salary;
    }
}
