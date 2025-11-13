package com.kunal.productinventorysystem.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;

import com.kunal.productinventorysystem.entity.ResponseStructure;
//@ControllerAdvice is a spring annotation used to handle exception,bind data, or apply common logic globally to all controllers in a centralized manner
@ControllerAdvice
public class ProductExceptionHandler {
	
	public ResponseEntity<ResponseStructure<String>> handlePNFE(ProductNotFoundException exception){
		ResponseStructure<String> structure = new ResponseStructure<>();
		
		structure.setMessage(exception.getMessage());
		structure.setStatuscode(HttpStatus.NOT_FOUND.value());
		structure.setData("Product not found");
		
		return new ResponseEntity<ResponseStructure<String>>( structure,HttpStatus.NOT_FOUND);
	}

}
