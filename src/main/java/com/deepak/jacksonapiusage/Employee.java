package com.deepak.jacksonapiusage;

public class Employee {

    private int id;
    private String ename;
    private String depart;
    private double salary;

    public Employee() {
        System.out.println("Employee no arg");
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", ename='" + ename + '\'' +
                ", depart='" + depart + '\'' +
                ", salary=" + salary +
                '}';
    }

    public Employee(int id, String ename, String depart, double salary) {
        System.out.println("employee all args");
        this.id = id;
        this.ename = ename;
        this.depart = depart;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEname() {
        return ename;
    }

    public void setEname(String ename) {
        this.ename = ename;
    }

    public String getDepart() {
        return depart;
    }

    public void setDepart(String depart) {
        this.depart = depart;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}
