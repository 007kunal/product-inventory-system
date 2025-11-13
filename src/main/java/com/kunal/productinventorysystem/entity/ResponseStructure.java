package com.kunal.productinventorysystem.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

//ResponseStructure<T> is a generic wrapper class used to send a consistent API response structure containind data (T),
//messages,and status across all end points

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ResponseStructure<T> {
	String message;
	private int statuscode;
	private T data;

}
