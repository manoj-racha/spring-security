package org.hartford.springsecuritydemo.service;

import org.hartford.springsecuritydemo.dao.MyUserDaoimpl;
import org.hartford.springsecuritydemo.model.MyUser;
import org.hartford.springsecuritydemo.repo.MyUserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


public class MyUserService implements UserDetailsService {
//    @Autowired
//    private MyUserDaoimpl myUserDaoimpl;


    private final MyUserRepo myUserRepo;
    private final PasswordEncoder passwordEncoder;

    public MyUserService(MyUserRepo myUserRepo, PasswordEncoder passwordEncoder) {
        this.myUserRepo = myUserRepo;
        this.passwordEncoder = passwordEncoder;
    }

    public MyUser addUser(MyUser myUser){
        myUser.setPassword(passwordEncoder.encode(myUser.getPassword()));
        return myUserRepo.save(myUser);
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        MyUser mu = myUserRepo.findByName(username);
        if(mu==null) throw new UsernameNotFoundException("User not found");
        return User.withUsername(mu.getName())
                .password(mu.getPassword())
                .roles(mu.getRolse())
                .build();
    }


}
