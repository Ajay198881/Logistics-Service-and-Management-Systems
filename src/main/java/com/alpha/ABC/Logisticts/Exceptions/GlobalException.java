package com.alpha.ABC.Logisticts.Exceptions;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.alpha.ABC.Logisticts.DTO.ResponseStructure;

@RestControllerAdvice
public class GlobalException {

	@ExceptionHandler(AddressIsAlreadyPresentException.class)
	public ResponseEntity<ResponseStructure<String>> AddressIsAlreadyPresentException(AddressIsAlreadyPresentException ex) {
		
		
		ResponseStructure<String> resStructure = new ResponseStructure<String>();
		resStructure.setStatuscode(HttpStatus.ALREADY_REPORTED.value());
		resStructure.setMessage("Address is Already Present");
		resStructure.setData("Address is Already Present");
		
		return new ResponseEntity<ResponseStructure<String>>(resStructure,HttpStatus.ALREADY_REPORTED);
		
	}
	
	
	@ExceptionHandler(AddressNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> AddressNotFoundException(AddressNotFoundException ex) {
		
		ResponseStructure<String> resStructure = new ResponseStructure<String>();
		resStructure.setStatuscode(HttpStatus.NOT_FOUND.value());
		resStructure.setMessage("Address is not found");
		resStructure.setData("Address is not found");
		
		return new ResponseEntity<ResponseStructure<String>>(resStructure,HttpStatus.NOT_FOUND);
		
	}
	
	@ExceptionHandler(CarrierAlreadyPresentexception.class)
	public ResponseEntity<ResponseStructure<String>> CarrierAlreadyPresentexception(CarrierAlreadyPresentexception ex) {
		
		ResponseStructure<String> resStructure = new ResponseStructure<String>();
		resStructure.setStatuscode(HttpStatus.ALREADY_REPORTED.value());
		resStructure.setMessage("Carrier is Already Present");
		resStructure.setData("Carrier is Already Present");
		
		return new ResponseEntity<ResponseStructure<String>>(resStructure,HttpStatus.ALREADY_REPORTED);
		
		
	}
	
	@ExceptionHandler(CarrierNotfoundException.class)
	public ResponseEntity<ResponseStructure<String>> CarrierNotfoundException(CarrierNotfoundException ex) {
		
		ResponseStructure<String> resStructure = new ResponseStructure<String>();
		resStructure.setStatuscode(HttpStatus.NOT_FOUND.value());
		resStructure.setMessage("Carrier is not found");
		resStructure.setData("Carrier is not found");
		
		return new ResponseEntity<ResponseStructure<String>>(resStructure,HttpStatus.NOT_FOUND);
		
	}
	
	@ExceptionHandler(TruckIsAlreadyPresentException.class)
	public ResponseEntity<ResponseStructure<String>> TruckIsAlreadyPresentException(TruckIsAlreadyPresentException ex) {
		
		ResponseStructure<String> resStructure = new ResponseStructure<String>();
		resStructure.setStatuscode(HttpStatus.ALREADY_REPORTED.value());
		resStructure.setMessage("Truck is Already Present");
		resStructure.setData("Truck is Already Present");
		
		return new ResponseEntity<ResponseStructure<String>>(resStructure,HttpStatus.ALREADY_REPORTED);
		
		
		
	}
	
	@ExceptionHandler(TruckIsNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> TruckIsNotFoundException(TruckIsNotFoundException ex) {
		
		ResponseStructure<String> resStructure = new ResponseStructure<String>();
		resStructure.setStatuscode(HttpStatus.NOT_FOUND.value());
		resStructure.setMessage("Truck is not found");
		resStructure.setData("Truck is not found");
		
		return new ResponseEntity<ResponseStructure<String>>(resStructure,HttpStatus.NOT_FOUND);
		
		
	}
	
	
	
	@ExceptionHandler(DriverIsalreadyPresentException.class)
	public ResponseEntity<ResponseStructure<String>> DriverIsalreadyPresentException(DriverIsalreadyPresentException ex) {
		
		ResponseStructure<String> resStructure = new ResponseStructure<String>();
		resStructure.setStatuscode(HttpStatus.ALREADY_REPORTED.value());
		resStructure.setMessage("Driver is already present");
		resStructure.setData("Driver is already present");
		
		return new ResponseEntity<ResponseStructure<String>>(resStructure,HttpStatus.ALREADY_REPORTED);
		
		
	}
	
	@ExceptionHandler(DriverNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> DriverNotFoundException(DriverNotFoundException ex) {
		
		ResponseStructure<String> resStructure = new ResponseStructure<String>();
		resStructure.setStatuscode(HttpStatus.NOT_FOUND.value());
		resStructure.setMessage("Driver is not found");
		resStructure.setData("Driver is not found");
		
		return new ResponseEntity<ResponseStructure<String>>(resStructure,HttpStatus.NOT_FOUND);
		
	}
	
	@ExceptionHandler(LoadingAddressIdIsNotFound.class)
	public ResponseEntity<ResponseStructure<String>> LoadingAddressIdIsNotFound(LoadingAddressIdIsNotFound ex) {
		
		ResponseStructure<String> resStructure = new ResponseStructure<String>();
		resStructure.setStatuscode(HttpStatus.NOT_FOUND.value());
		resStructure.setMessage("LoadingAddressId is not found");
		resStructure.setData("LoadingAddressId is not found");
		
		return new ResponseEntity<ResponseStructure<String>>(resStructure,HttpStatus.NOT_FOUND);
		
	}
	
	@ExceptionHandler(UnloadingIdIsNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> UnloadingIdIsNotFoundException(UnloadingIdIsNotFoundException ex) {
		
		ResponseStructure<String> resStructure = new ResponseStructure<String>();
		resStructure.setStatuscode(HttpStatus.NOT_FOUND.value());
		resStructure.setMessage("UnLoadingAddressId is not found");
		resStructure.setData("UnLoadingAddressId is not found");
		
		return new ResponseEntity<ResponseStructure<String>>(resStructure,HttpStatus.NOT_FOUND);
		
	}
	
	@ExceptionHandler(OrderIdIsAlreadyPresentException.class)
	public ResponseEntity<ResponseStructure<String>> OrderIdIsAlreadyPresentException(OrderIdIsAlreadyPresentException ex) {
		
		ResponseStructure<String> resStructure = new ResponseStructure<String>();
		resStructure.setStatuscode(HttpStatus.ALREADY_REPORTED.value());
		resStructure.setMessage(" Duplicate OrderId is not Allowed");
		resStructure.setData("Duplicate OrderId is not Allowed");
		
		return new ResponseEntity<ResponseStructure<String>>(resStructure,HttpStatus.ALREADY_REPORTED);
		
		
	}
	
	@ExceptionHandler(CargoIdIsAlreadyPresenrException.class)
	public ResponseEntity<ResponseStructure<String>> CargoIdIsAlreadyPresenrException(CargoIdIsAlreadyPresenrException ex) {
		
		ResponseStructure<String> resStructure = new ResponseStructure<String>();
		resStructure.setStatuscode(HttpStatus.ALREADY_REPORTED.value());
		resStructure.setMessage(" Duplicate CargoId is not Allowed");
		resStructure.setData("Duplicate CargoId is not Allowed");
		
		return new ResponseEntity<ResponseStructure<String>>(resStructure,HttpStatus.ALREADY_REPORTED);
		
	}
	
	@ExceptionHandler(TruckIdIsNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> TruckIdIsNotFoundException(TruckIdIsNotFoundException ex) {
		
		ResponseStructure<String> resStructure = new ResponseStructure<String>();
		resStructure.setStatuscode(HttpStatus.NOT_FOUND.value());
		resStructure.setMessage("Truck Id is not found");
		resStructure.setData("Truck Id is not found");
		
		return new ResponseEntity<ResponseStructure<String>>(resStructure,HttpStatus.NOT_FOUND);
		
	}
	
	@ExceptionHandler(DriverIdIsNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> DriverIdIsNotFoundException(DriverIdIsNotFoundException ex) {
		
		ResponseStructure<String> resStructure = new ResponseStructure<String>();
		resStructure.setStatuscode(HttpStatus.NOT_FOUND.value());
		resStructure.setMessage("Driver Id is not found");
		resStructure.setData("Driver Id is not found");
		
		return new ResponseEntity<ResponseStructure<String>>(resStructure,HttpStatus.NOT_FOUND);
		
		
	}
	
	@ExceptionHandler(CarrierIdIsnotFoundexception.class)
	public ResponseEntity<ResponseStructure<String>> CarrierIdIsnotFoundexception(CarrierIdIsnotFoundexception ex) {
	
		ResponseStructure<String> resStructure = new ResponseStructure<String>();
		resStructure.setStatuscode(HttpStatus.NOT_FOUND.value());
		resStructure.setMessage("Carrier Id is not found");
		resStructure.setData("Carrier Id is not found");
		
		return new ResponseEntity<ResponseStructure<String>>(resStructure,HttpStatus.NOT_FOUND);
		
	}
	
	@ExceptionHandler(OrderIdIsNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> OrderIdIsNotFoundException(OrderIdIsNotFoundException ex) {
		
		ResponseStructure<String> resStructure = new ResponseStructure<String>();
		resStructure.setStatuscode(HttpStatus.NOT_FOUND.value());
		resStructure.setMessage("Order Id is not found");
		resStructure.setData("Order Id is not found");
		
		return new ResponseEntity<ResponseStructure<String>>(resStructure,HttpStatus.NOT_FOUND);
		
		
	}
	
	@ExceptionHandler(TruckIdNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> TruckIdNotFoundException(TruckIdNotFoundException ex) {
		
		ResponseStructure<String> resStructure = new ResponseStructure<String>();
		resStructure.setStatuscode(HttpStatus.NOT_FOUND.value());
		resStructure.setMessage("Truck Id is not found");
		resStructure.setData("Truck Id is not found");
		
		return new ResponseEntity<ResponseStructure<String>>(resStructure,HttpStatus.NOT_FOUND);
		
		
	}
	
	@ExceptionHandler(CargoWeightIsMorethanTruckCapacityException.class)
	public ResponseEntity<ResponseStructure<String>> CargoWeightIsMorethanTruckCapacityException(CargoWeightIsMorethanTruckCapacityException ex) {
		
		ResponseStructure<String> resStructure = new ResponseStructure<String>();
		resStructure.setStatuscode(HttpStatus.EXPECTATION_FAILED.value());
		resStructure.setMessage("Cargo weight is morethan truck capacity");
		resStructure.setData("Cargo weight is morethan truck capacity");
		
		return new ResponseEntity<ResponseStructure<String>>(resStructure,HttpStatus.EXPECTATION_FAILED);
		
	}
	
	@ExceptionHandler(LaodingIdAndUnloadingIdMustbeDifferentException.class)
	public ResponseEntity<ResponseStructure<String>> LaodingIdAndUnloadingIdMustbeDifferentException(LaodingIdAndUnloadingIdMustbeDifferentException ex) {
		
		ResponseStructure<String> resStructure = new ResponseStructure<String>();
		resStructure.setStatuscode(HttpStatus.EXPECTATION_FAILED.value());
		resStructure.setMessage("Loading id and unloading id must be different");
		resStructure.setData("Loading id and unloading id must be different");
		
		return new ResponseEntity<ResponseStructure<String>>(resStructure,HttpStatus.EXPECTATION_FAILED);
		
	}
	
	@ExceptionHandler(OrderIsNotPlacedYetException.class)
	public ResponseEntity<ResponseStructure<String>> OrderIsNotPlacedYetException(OrderIsNotPlacedYetException ex) {
		
		ResponseStructure<String> resStructure = new ResponseStructure<String>();
		resStructure.setStatuscode(HttpStatus.EXPECTATION_FAILED.value());
		resStructure.setMessage("Order is not placed yet");
		resStructure.setData("Order is not placed yet");
		
		return new ResponseEntity<ResponseStructure<String>>(resStructure,HttpStatus.EXPECTATION_FAILED);
		
	}
	
	@ExceptionHandler(LoadingNotassignedException.class)
	public ResponseEntity<ResponseStructure<String>> LoadingNotassignedException(LoadingNotassignedException ex) {
		
		ResponseStructure<String> resStructure = new ResponseStructure<String>();
		resStructure.setStatuscode(HttpStatus.EXPECTATION_FAILED.value());
		resStructure.setMessage("Loading is not assigned yet");
		resStructure.setData("Loading is not assigned yet");
		
		return new ResponseEntity<ResponseStructure<String>>(resStructure,HttpStatus.EXPECTATION_FAILED);
		
	}
	@ExceptionHandler(org.springframework.web.HttpRequestMethodNotSupportedException.class)
	public ResponseEntity<ResponseStructure<String>> HttpRequestMethodNotSupportedException(org.springframework.web.HttpRequestMethodNotSupportedException ex) {
		
		ResponseStructure<String> resStructure = new ResponseStructure<String>();
		resStructure.setStatuscode(ex.getStatusCode().value());
		resStructure.setMessage(ex.getMessage());
		resStructure.setData(ex.getDetailMessageCode());
		
		return new ResponseEntity<ResponseStructure<String>>(resStructure,ex.getStatusCode());
		
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ResponseStructure<Map<String, String>>> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
		
		
		List<FieldError> errors=ex.getFieldErrors();
		
		Map<String, String> validationlist= new HashMap<String, String>();
		
		for (FieldError fieldError : errors) {
		
			validationlist.put(fieldError.getField(), fieldError.getDefaultMessage());
		}
		
		ResponseStructure<Map<String, String>> responseStructure = new ResponseStructure<Map<String,String>>();
		responseStructure.setStatuscode(HttpStatus.NOT_ACCEPTABLE.value());
		responseStructure.setMessage("validation problem...");
		responseStructure.setData(validationlist);
		
		return new ResponseEntity<ResponseStructure<Map<String, String>>>(responseStructure,HttpStatus.NOT_ACCEPTABLE);
	}
	
	
}
