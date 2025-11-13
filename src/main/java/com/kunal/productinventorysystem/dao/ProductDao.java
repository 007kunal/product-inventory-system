package com.kunal.productinventorysystem.dao;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.kunal.productinventorysystem.entity.Product;
import com.kunal.productinventorysystem.repository.ProductRepository;

@Repository
//@Repository is a sping annotation that marks a class as a dara access objest
//enabling exception translation and allowing it to interact with database layer
public class ProductDao {
	@Autowired
	private ProductRepository productRepository;
	
//create product
	
	//save a single product
	public Product createProduct(Product product) {
		return productRepository.save(product);
	}
	//save multiple products
	public List<Product> saveAll(List<Product>products){
		return productRepository.saveAll(products);
	}
	
//get all product
	
	public List<Product> getAllProduct(){
		return productRepository.findAll();
	}	
	
//get product by id
	public Optional<Product> getProductById(long id){
		return productRepository.findById(id);
	}
	
// update product 
	public Product updateProductById(Product product,long id) {
		return productRepository.save(product);
	}
	
//delete by id
	public boolean deletedById(long id) {
		Optional<Product> recProduct =getProductById(id);
		
		if(recProduct.isPresent()) {
			productRepository.delete(recProduct.get());
			return true;
		}
		return false;
		
		
	}
	
	
	

}
