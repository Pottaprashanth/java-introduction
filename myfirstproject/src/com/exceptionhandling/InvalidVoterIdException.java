package com.exceptionhandling;

public class InvalidVoterIdException extends Exception {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	InvalidVoterIdException(String msg){
		super(msg);
	}

}
