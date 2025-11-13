package com.kunal.productinventorysystem.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.kunal.productinventorysystem.entity.Product;
import com.kunal.productinventorysystem.entity.ResponseStructure;
import com.kunal.productinventorysystem.service.ProductService;

@RestController
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping(value="/productCreated")
    public ResponseEntity<ResponseStructure<List<Product>>> createProduct(@RequestBody List<Product> products) {
        return productService.createProducts(products);
    }
    
    @GetMapping(value="/getAllProduct")
    public ResponseEntity<ResponseStructure<List<Product>>>getAllProduct(){
    	return productService.getAllProduct();
    }
    @GetMapping(value="/getProduct/{id}")
    public ResponseEntity<ResponseStructure<Optional<Product>>> getProductById( @PathVariable long id){
    	return productService.getProductById(id);
    }
    
    @PutMapping(value="/updateProduct/{id}")
    public ResponseEntity<ResponseStructure<Product>> updateProductById(@RequestBody Product product,@PathVariable long id){
    	return productService.updateProductById(product, id);
    }
    @DeleteMapping(value="/delete/{id}")
    public ResponseEntity<ResponseStructure<String>> deleteById(@PathVariable long  id){
    	return productService.deleteById(id);
    	
    }

}
