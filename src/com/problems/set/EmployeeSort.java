package com.problems.set;

import java.util.TreeSet;

class Employee implements Comparable<Employee> {

    String name;
    int salary;

    public Employee(String name,int salary){
        this.name = name;
        this.salary = salary;
    }

    @Override
    public int compareTo(Employee e) {
        return  Integer.compare(this.salary, e.salary);
    }

    @Override
    public String toString(){
        return name + ":" + salary;
    }
}

//sorting the employee based on salary
public class EmployeeSort {
    
    public static void main(String[] args) {
        
        TreeSet<Employee> employees = new TreeSet<>();

        employees.add(new Employee("Alice", 5000));
        employees.add(new Employee("Bob", 3000));
        employees.add(new Employee("Charlie", 4000));

        System.out.println(employees);
    }
    
}
