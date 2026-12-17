package com.acme.basics;

public class WifiNetwork {


    public String name = "MyWiFi";

    private String password = "Java@123";


    private String code = "pass123";


    public String getPassword() {
        return password;
    }

    public void changePassword(String c , String pass) {

        if (c.equals(code)) {
            password = pass;
            System.out.println("Password is changed");
        } else {
            System.out.println("Code is Invalid");
        }

    }

}
