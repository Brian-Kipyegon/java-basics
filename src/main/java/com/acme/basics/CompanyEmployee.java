package com.acme.basics;

public class CompanyEmployee {

    int id;
    String name;

    public void printEmployee() {
        System.out.println(id);
        System.out.println(name);
    }

    public CompanyEmployee(int i, String n) {

        id = i;
        name = n;

    }

    public static void main(String[] args) {

        CompanyEmployee emp1 = new CompanyEmployee(101, "John");
        emp1.printEmployee();


        CompanyEmployee empl2 = new CompanyEmployee(102, "Smith");
        empl2.printEmployee();

    }

}
