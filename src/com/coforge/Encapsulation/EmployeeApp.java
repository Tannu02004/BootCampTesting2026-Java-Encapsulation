package com.coforge.Encapsulation;
class Employee {
    private int empId;
    private String name;
    private double salary;
 
    public void setEmpId(int id) {
        empId = id;
    }
 
    public void setName(String empName) {
        name = empName;
    }
 
    public void setSalary(double sal) {
        if (sal > 0) {
            salary = sal;
        }
    }
 
    public int getEmpId() {
        return empId;
    }
 
    public String getName() {
        return name;
    }
 
    public double getSalary() {
        return salary;
    }
}
 
public class EmployeeApp {
    public static void main(String[] args) {
 
        Employee emp = new Employee();
        emp.setEmpId(101);
        emp.setName("Tanya Goyal");
        emp.setSalary(55000);
 
        System.out.println("Employee ID   : " + emp.getEmpId());
        System.out.println("Employee Name : " + emp.getName());
        System.out.println("Salary        : " + emp.getSalary());
    }
}