package com.acme.basics;

public class DataTypes {
    public static void main(String[] args) {
        byte age = 30;
        short employeeId = 1234;
        int salary = 500000;
        long mobile = 39473754734784734L;

        float rating = 4.78f;
        double bonus = 1234.97546393;

        char grade = 'A';

        boolean isActive = true;

        System.out.println("age        = " + age);
        System.out.println("employeeId = " + employeeId);
        System.out.println("salary     = " + salary);
        System.out.println("mobile     = " + mobile);
        System.out.println("rating     = " + rating);
        System.out.println("bonus      = " + bonus);
        System.out.println("grade      = " + grade);
        System.out.println("isActive   = " + isActive);

        // ---- Reference data types ----
        // The variable holds a reference (address) to an object, not the value itself.
        // Default value for an unassigned reference field is null.

        // String: an object, but Java lets you create it with a literal.
        String name = "Brian";
        String team = new String("Tufin QA");

        // Arrays: fixed size, every element the same type, index starts at 0.
        int[] ports = {22, 80, 443, 8443};
        String[] hosts = new String[3];   // elements start as null
        hosts[0] = "192.168.1.5";
        hosts[1] = "192.168.1.10";

        // Objects: created from a class with new.
        Object something = new Object();
        StringBuilder sb = new StringBuilder("rule-");
        sb.append(1);

        // null: a reference that points to nothing.
        String notSet = null;

        System.out.println();
        System.out.println("name          = " + name);
        System.out.println("team          = " + team);
        System.out.println("name length   = " + name.length());     // objects have methods
        System.out.println("ports[2]      = " + ports[2]);
        System.out.println("ports.length  = " + ports.length);
        System.out.println("hosts         = " + java.util.Arrays.toString(hosts));
        System.out.println("sb            = " + sb);
        System.out.println("something     = " + something);        // ClassName@hashcode
        System.out.println("notSet        = " + notSet);

        // Copying a reference copies the address, so both names point to the same array.
        int[] samePorts = ports;
        samePorts[0] = 2222;
        System.out.println("ports[0] after changing samePorts[0] = " + ports[0]);
    }
}
