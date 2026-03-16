package org.hartford.springsecuritydemo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity

public class MyUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public MyUser(Long id, String name, String password, String rolse) {
        this.id = id;
        this.name = name;
        this.password = password;
        this.rolse = rolse;
    }

    private String name;

    private String password;

    private String rolse;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRolse() {
        return rolse;
    }

    public void setRolse(String rolse) {
        this.rolse = rolse;
    }

    public MyUser() {
    }

    public MyUser(String name, String password, String rolse) {
        this.name = name;
        this.password = password;
        this.rolse = rolse;
    }


}


