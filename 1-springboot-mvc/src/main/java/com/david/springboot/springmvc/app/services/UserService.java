package com.david.springboot.springmvc.app.services;

import com.david.springboot.springmvc.app.entitis.User;

import java.util.List;
import java.util.Optional;

public interface UserService {

    List<User> finAll();
    Optional<User> findById(Long id);
    User save (User user);
    void remove (Long id);

}
