package com.javaweb.controllerAdvice;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.javaweb.customException.FieldRequiredException;
import com.javaweb.model.ErrorResponseDTO;

@ControllerAdvice
public class ControllerAdvisor extends ResponseEntityExceptionHandler{
	@ExceptionHandler(FieldRequiredException.class)
	public ResponseEntity<Object> hanldeFieldRequiredException(FieldRequiredException ex, WebRequest request){
		ErrorResponseDTO err = new ErrorResponseDTO();
		err.setError(ex.getMessage());
		List<String> details = new ArrayList<>();
		details.add("Kiem tra lai vi name hoac numberOfBaseMents dang bi null!");
		err.setDetails(details);
		return new ResponseEntity<>(err,HttpStatus.INTERNAL_SERVER_ERROR);
	}
}





