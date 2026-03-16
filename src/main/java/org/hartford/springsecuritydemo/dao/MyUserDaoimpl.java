package org.hartford.springsecuritydemo.dao;

import org.hartford.springsecuritydemo.model.MyUser;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class MyUserDaoimpl {
    private List<MyUser> users = new ArrayList<>();
    private PasswordEncoder passwordEncoder;

    public MyUserDaoimpl(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
        users.add(new MyUser("user", passwordEncoder.encode("password"), "USER"));
        users.add(new MyUser("admin", passwordEncoder.encode("password"), "ADMIN"));
    }

    public MyUser findByName(String name) {
        List<MyUser> u =  users.stream()
                .filter(myUser -> myUser.getName().equals(name))
                .toList();
                if(u.size()<1)
                    return null;
                return u.get(0);
    }

    public MyUser save(MyUser myUser) {
        users.add(myUser);
        return myUser;
    }
}
