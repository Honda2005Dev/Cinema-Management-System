package com.cinema.CinemaManagementSystem.repository;
import com.cinema.CinemaManagementSystem.Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {

}

