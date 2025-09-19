package com.david.springboot.springmvc.app.repositories;

import com.david.springboot.springmvc.app.entitis.User;
import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository<User, Long> {

}
