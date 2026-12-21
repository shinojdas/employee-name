package com.example.employee;
import jakarta.persistence.*;

@Entity
public class Employee {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String department;
    private double salary;
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String n) { this.name = n; }
    public String getDepartment() { return department; }
    public void setDepartment(String d) { this.department = d; }
    public double getSalary() { return salary; }
    public void setSalary(double s) { this.salary = s; }
}
