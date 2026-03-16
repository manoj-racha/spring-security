package org.hartford.springsecuritydemo.repo;

import org.hartford.springsecuritydemo.model.MyUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MyUserRepo extends JpaRepository<MyUser,Long> {
    MyUser findByName(String username);
}
