package org.hartford.springsecuritydemo.controller;

public class JwtRequest {
    private String name;
    private String password;

    public JwtRequest() {
    }

    public JwtRequest(String name, String password) {
        this.name = name;
        this.password = password;
    }

    public String getUsername() {
        return name;
    }

    public void setUsername(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
