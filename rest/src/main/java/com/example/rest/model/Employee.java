package com.example.rest.model;

import jakarta.persistence.*;
@Entity
@Table(name="employee")
public class Employee{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String dept;
    private double salary;
    public Employee(Long id,String name, String dept,double salary){
        this.id=id;
        this.name=name;
        this.dept=dept;
        this.salary=salary;
    }
    public Long getid(){
        return id;
    }
    public void setid(Long id){
        this.id=id;
    }
    public String getname(){
        return name;
    }
    public void setname(String name){
        this.name=name;
    }
    public String getdept(){
        return dept;
    }
    public void setdept(String dept){
        this.dept=dept;
    }
    public double getsalary(){
        return salary;
    }
    public void setsalary(double salary){
        this.salary=salary;
    }
}
