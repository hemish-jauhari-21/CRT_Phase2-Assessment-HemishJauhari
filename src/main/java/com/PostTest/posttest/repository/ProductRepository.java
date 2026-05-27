package com.PostTest.posttest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {

    @Query("SELECT * FROM products p WHERE p.price < :price AND p.category LIKE :category ")
    public void FindProduct(@Param("price") String price, @Param("category") String category);
}
