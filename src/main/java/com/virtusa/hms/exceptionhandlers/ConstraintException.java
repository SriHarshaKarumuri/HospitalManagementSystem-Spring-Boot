package com.virtusa.hms.exceptionhandlers;

import java.util.Set;

import javax.validation.ConstraintViolation;

public class ConstraintException {
	
	public ConstraintException (Set<ConstraintViolation> se) {
		super();
	}

}
