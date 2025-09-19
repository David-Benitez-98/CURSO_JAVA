package com.david.springboot.springmvc.app.services;

import com.david.springboot.springmvc.app.entitis.User;
import com.david.springboot.springmvc.app.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class UserServicelmpl implements UserService{

    private final UserRepository repository;
    public UserServicelmpl(UserRepository repository) {
        this.repository = repository;
    }


    @Transactional(readOnly = true)
    @Override
    public List<User> finAll() {
        return (List<User>) this.repository.findAll();
    }

    @Transactional(readOnly = true)
    @Override
    public Optional<User> findById(Long id) {
        return repository.findById(id);
    }
    @Transactional
    @Override
    public User save(User user) {
        return (User) repository.save(user);

    }

    @Override
    public void remove(Long id) {
        repository.deleteById(id);
    }
}
