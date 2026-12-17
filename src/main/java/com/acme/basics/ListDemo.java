package com.acme.basics;

import java.util.ArrayList;

public class ListDemo {

    public static void main(String[] args) {

        // ArrayList holds objects, not primitives: use the wrapper class
        // text   - String
        // number - Integer

        // Object of ArrayList
        ArrayList<String> names = new ArrayList<>();

        //Add elements to ArrayList
        names.add("Mike");  //0
        names.add("Smith"); //1
        names.add("John"); //2
        names.add("Ali"); //3
        names.add("Mike"); //4

        // names.remove(1);

        // get elements
        // System.out.println(names.get(2));



        // for loop

        for (int i = 0 ; i <names.size() ; i++) {
            System.out.println(names.get(i));
        }

    }
}
