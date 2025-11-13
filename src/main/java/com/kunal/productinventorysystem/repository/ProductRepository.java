package com.kunal.productinventorysystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kunal.productinventorysystem.entity.Product;

public interface ProductRepository  extends JpaRepository<Product, Long>{
	
	
	

}
