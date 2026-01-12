package com.Inventory.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Inventory.Entity.Product;

 

public interface productReposity extends JpaRepository<Product, Integer> {

}
