package com.kunal.productinventorysystem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.kunal.productinventorysystem.ProductInventorySystemApplication;
import com.kunal.productinventorysystem.dao.ProductDao;
import com.kunal.productinventorysystem.entity.Product;
import com.kunal.productinventorysystem.entity.ResponseStructure;
import com.kunal.productinventorysystem.exception.ProductNotFoundException;
import com.kunal.productinventorysystem.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    private final ProductInventorySystemApplication productInventorySystemApplication;

    @Autowired
    private ProductDao productDao;

    ProductService(ProductInventorySystemApplication productInventorySystemApplication, ProductRepository productRepository) {
        this.productInventorySystemApplication = productInventorySystemApplication;
        this.productRepository = productRepository;
    }

    //API SAVE ALL PRODUCT
    public ResponseEntity<ResponseStructure<List<Product>>> createProducts(List<Product> products) {
        // Save all products
        List<Product> savedProducts = productDao.saveAll(products);
        // Build the response
        ResponseStructure<List<Product>> structure = new ResponseStructure<>();
        structure.setData(savedProducts);
        structure.setMessage("Products Saved Successfully");
        structure.setStatuscode(HttpStatus.CREATED.value());
        return new ResponseEntity<>(structure, HttpStatus.CREATED);
    }
    
    //API GET ALL PRODUCT
    public ResponseEntity<ResponseStructure<List<Product>>>getAllProduct(){
    	ResponseStructure<List<Product>> structure = new ResponseStructure<>();
    	List<Product> recProduct=productDao.getAllProduct();
    	if(recProduct.size()>0) {
    		structure.setMessage("product found");
    		structure.setData(recProduct);
    		structure.setStatuscode(HttpStatus.OK.value());
    		return new ResponseEntity<ResponseStructure<List<Product>>>(structure,HttpStatus.OK);
    	}
    	throw new ProductNotFoundException("Product not found");
    }
    
    
    //API GET PRODUCT BY ID
     public ResponseEntity<ResponseStructure<Optional<Product>>> getProductById(long id){
    	 ResponseStructure<Optional<Product>>structure=new ResponseStructure<>();
    	 Optional<Product> recProduct=productDao.getProductById(id);
    	 if(recProduct.isPresent()) {
    		structure.setMessage("Product found");
     		structure.setData(recProduct);
     		structure.setStatuscode(HttpStatus.OK.value());
     		
     		return new ResponseEntity<ResponseStructure<Optional<Product>>>(structure,HttpStatus.OK);
    	 }
         throw new ProductNotFoundException("Id"+id+"Product not found");
     }
     
     
     //API UPDATE PRODUCT
     public ResponseEntity<ResponseStructure<Product>> updateProductById(Product product,long id){
    	 ResponseStructure<Product> structure= new ResponseStructure<>();
    	 Optional<Product> recProduct=productDao.getProductById(id);
    	 
    	 if(recProduct.isPresent()) {
    		 Product existProduct= recProduct.get();
    		 existProduct.setName(product.getName());
    		 existProduct.setCategory(product.getCategory());
    		 existProduct.setQuantity(product.getQuantity());
    		 existProduct.setPrice(product.getPrice());
    		 existProduct.setStatus(product.getStatus());
    		 
    		 Product updateProduct=productDao.createProduct(existProduct);
    		 structure.setMessage("Product updated successfully");
    		 structure.setData(updateProduct);
    		 structure.setStatuscode(HttpStatus.OK.value());
    		 return  new ResponseEntity<ResponseStructure<Product>>(structure,HttpStatus.OK);
    	 }
         throw new ProductNotFoundException("Product not found by Id:"+id);
    	 
     }
     
     
     //API DELETE PRODUCT
     public ResponseEntity<ResponseStructure<String>> deleteById(long id){
    	 ResponseStructure<String> structure=new ResponseStructure<>();
    	 Optional<Product> recProduct = productDao.getProductById(id);
    	 
    	 if(recProduct.isPresent()) {
    		 structure.setMessage("Product delete by id");
    		 structure.setData("Deleted successfully");
    		 structure.setStatuscode(HttpStatus.NO_CONTENT.value());
    		 return new ResponseEntity<ResponseStructure<String>>(structure,HttpStatus.NO_CONTENT);
    		 
    	 }
         throw new ProductNotFoundException("Product not found by Id:"+id);
  
     }
    
    
    
    
    
    
    
    
    
    
}
