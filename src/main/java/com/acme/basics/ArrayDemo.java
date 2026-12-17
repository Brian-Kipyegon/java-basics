package com.acme.basics;

public class ArrayDemo {

    public static void main(String[] args) {

        String[] browsers = { "Chrome", "Firefox", "Edge" };

        int[] marks = { 50, 60, 70, 80 };

        // System.out.println(browsers[5]);

        int size = browsers.length;

        System.out.println(size);

        int index = 5;

        if (index < size) {
            System.out.println(browsers[index]);
        } else {
            System.out.println("Invalid index");
        }

    }
}
