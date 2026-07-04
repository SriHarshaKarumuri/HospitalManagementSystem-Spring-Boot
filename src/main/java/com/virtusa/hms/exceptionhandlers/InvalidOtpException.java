package com.virtusa.hms.exceptionhandlers;
public class InvalidOtpException extends RuntimeException {
	public InvalidOtpException() {
		super("OTP INVALID!!! ");
	}
}
