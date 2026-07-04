package com.virtusa.hms.exceptionhandlers;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import javax.validation.ConstraintViolation;
import javax.validation.ConstraintViolationException;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.ServletWebRequest;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.virtusa.hms.entity.ApiError;



@ControllerAdvice
public class MyExceptionHandler extends ResponseEntityExceptionHandler {



   @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatus status, WebRequest request) {
        BindingResult bindingResult = ex.getBindingResult();
        List<FieldError> fieldErrors = bindingResult.getFieldErrors();
        List<String> errors = fieldErrors
                .stream()
                .map(err -> err.getField() + ":" + err.getDefaultMessage())
                .collect(Collectors.toList());



       ApiError apiError = new ApiError();
        apiError.setErrors(errors);
        apiError.setStatus(HttpStatus.BAD_REQUEST);
        apiError.setPath(request.getDescription(false));



       return new ResponseEntity<>(
                apiError, new HttpHeaders(), apiError.getStatus());
    }



   @ExceptionHandler({ConstraintViolationException.class})
    public ResponseEntity<Object> handleConstraintViolation(
            ConstraintViolationException ex, ServletWebRequest request) {

       Set<ConstraintViolation<?>> constraintViolations = ex.getConstraintViolations();
        List<String> errors = constraintViolations
                .stream()
                .map(err -> err.getRootBeanClass().getName() + " " +
                        err.getPropertyPath() + ": " + err.getMessage())
                .collect(Collectors.toList());

       ApiError apiError = new ApiError();
        apiError.setErrors(errors);
        apiError.setStatus(HttpStatus.BAD_REQUEST);
        apiError.setPath(request.getRequest().getRequestURI());
        return new ResponseEntity<>(
                apiError, new HttpHeaders(), apiError.getStatus());
    }
   
   
   @ExceptionHandler({DataIntegrityViolationException.class})
   public ResponseEntity<Object> handleDataIntegrityViolationException(
		   DataIntegrityViolationException ex, ServletWebRequest request) {

      String constraintViolations = ex.getRootCause().toString();
       List<String> errors = new ArrayList<>();
       errors.add(constraintViolations);

      ApiError apiError = new ApiError();
       apiError.setErrors(errors);
       apiError.setStatus(HttpStatus.BAD_REQUEST);
       apiError.setPath(request.getRequest().getRequestURI());
       return new ResponseEntity<>(
               apiError, new HttpHeaders(), apiError.getStatus());
   }



}
