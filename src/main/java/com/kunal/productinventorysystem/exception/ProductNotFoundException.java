package com.kunal.productinventorysystem.exception;


public class ProductNotFoundException extends RuntimeException {
	
	public ProductNotFoundException(String message) {
		super(message);
	}

}
