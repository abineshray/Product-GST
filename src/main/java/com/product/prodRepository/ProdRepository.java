package com.product.prodRepository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.product.prodEntity.Product;

public interface ProdRepository extends JpaRepository<Product, Integer>{

}
