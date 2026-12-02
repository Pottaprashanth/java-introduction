package com.exceptionhandling.vechileregistration;

public class InvalidAgeForRegistrationException extends Exception {
	public InvalidAgeForRegistrationException(String msg){
	super(msg);
}
}
