package com.alpha.ABC.Logisticts.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.alpha.ABC.Logisticts.DTO.ResponseStructure;
import com.alpha.ABC.Logisticts.Entity.Carrier;
import com.alpha.ABC.Logisticts.Exceptions.CarrierAlreadyPresentexception;
import com.alpha.ABC.Logisticts.Exceptions.CarrierNotfoundException;
import com.alpha.ABC.Logisticts.Repository.CarrierRepository;

@Service
public class CarrierService {

	@Autowired
	CarrierRepository carrierrepository;
	
	public ResponseEntity<ResponseStructure<Carrier>> savecarrier(Carrier carrier) {
		
		Optional<Carrier> optionalcarrier = carrierrepository.findById(carrier.getId());
		
		if(optionalcarrier.isPresent()) {
			throw new CarrierAlreadyPresentexception();
		}
		else {
			
			carrierrepository.save(carrier);
			
			ResponseStructure<Carrier> rsStructure = new ResponseStructure<Carrier>();
			
			rsStructure.setStatuscode(HttpStatus.CREATED.value());
			rsStructure.setMessage("Carrier stored");
			rsStructure.setData(carrier);
			return new ResponseEntity<ResponseStructure<Carrier>>(rsStructure,HttpStatus.CREATED);
		}
	}

	public ResponseEntity<ResponseStructure<Carrier>> findcarrierbyid(int id) {
		
		Carrier carrierfound=carrierrepository.findById(id).orElseThrow(()-> new CarrierNotfoundException());
		
		ResponseStructure<Carrier> carResponseStructure = new ResponseStructure<Carrier>();
		carResponseStructure.setStatuscode(HttpStatus.FOUND.value());
		carResponseStructure.setMessage("Carrier with id"+id+" is found");
		carResponseStructure.setData(carrierfound);
		
		return new ResponseEntity<ResponseStructure<Carrier>>(carResponseStructure,HttpStatus.FOUND);
	}

	public ResponseEntity<ResponseStructure<Carrier>> deletecarrierbyid(int id) {
		
		Carrier carrierfound=carrierrepository.findById(id).orElseThrow(()-> new CarrierNotfoundException() );
		
		 carrierrepository.delete(carrierfound);
		
		ResponseStructure<Carrier> carResponseStructure = new ResponseStructure<Carrier>();
		carResponseStructure.setStatuscode(HttpStatus.FOUND.value());
		carResponseStructure.setMessage("Carrier with id"+id+" is deleted");
		carResponseStructure.setData(carrierfound);
		
		return new ResponseEntity<ResponseStructure<Carrier>>(carResponseStructure,HttpStatus.FOUND);
	

		
	}

}
