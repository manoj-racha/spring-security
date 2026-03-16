package org.hartford.springsecuritydemo;

import org.hartford.springsecuritydemo.dao.MyUserDaoimpl;
import org.hartford.springsecuritydemo.repo.MyUserRepo;
import org.hartford.springsecuritydemo.service.MyUserService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.core.userdetails.UserDetailsService;

@SpringBootApplication
public class SpringSecurityDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringSecurityDemoApplication.class, args);
    }
    
    @Bean
    public UserDetailsService getUserDetailsService(MyUserRepo myUserRepo, PasswordEncoder passwordEncoder) {
        return new MyUserService(myUserRepo, passwordEncoder);
    }

    @Bean
    public PasswordEncoder getPasswordEncoderManager(){
        return new BCryptPasswordEncoder();
    }

}
