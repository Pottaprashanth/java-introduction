package com.exceptionhandling;

public class MinimumAgeException extends Exception {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	MinimumAgeException(String msg){
		super(msg);
	}
}
