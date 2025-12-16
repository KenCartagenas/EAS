package com.myapp;

public class Admin {
    String username = "admin";
    String password = "admin";

    Boolean isCredentialsCorrect(String username, String password) {
        if(this.username.equals(username) && this.password.equals(password))
            return true;
        return false;
    }

    void changeCredentials(String username, String password) {
        this.password = password;
        this.username = username;
    }
}