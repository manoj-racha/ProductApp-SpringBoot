package com.hartford.product.repo;


import com.hartford.product.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Productrepo extends JpaRepository<Product, Integer> {
}
