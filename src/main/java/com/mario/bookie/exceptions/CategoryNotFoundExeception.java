package com.mario.bookie.exceptions;

public class CategoryNotFoundExeception extends RuntimeException{

	private static final long serialVersionUID = 1L;
	
	public CategoryNotFoundExeception(String message){
		super(message);
	}

}
