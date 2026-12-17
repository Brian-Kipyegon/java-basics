package com.acme.basics;

public class Employee {

    String name;
    int salary;

    public void printEmployee() {
        System.out.println(name);
        System.out.println(salary);
    }

    public static void main(String[] args) {

        Employee john = new Employee();

        john.name = "John";
        john.salary = 100;

        john.printEmployee();


        Employee smith = new Employee();
        smith.name = "Smith";
        smith.salary = 200;
        smith.printEmployee();


    }
}
