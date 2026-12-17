package com.acme.basics;

public class StringCompare {
    public static void main(String[] args) {
        String a = "tufin";
        String b = new String("tufin");

        System.out.println("a == b      : " + (a == b));      // false
        System.out.println("a.equals(b) : " + a.equals(b));   // true

        // == checks whether a and b are the same object in memory (b was created as a new object, so false),
        // while equals() compares the actual text (same characters, so true), so tests must use equals().
    }
}
