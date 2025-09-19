package com.david.curso.java.springboot.backed.repositories;

import com.david.curso.java.springboot.backed.entities.Product;
import org.springframework.data.repository.CrudRepository;

public interface ProductRepository extends CrudRepository<Product, Long> {
}
