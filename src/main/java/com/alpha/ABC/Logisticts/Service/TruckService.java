package com.alpha.ABC.Logisticts.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.alpha.ABC.Logisticts.DTO.ResponseStructure;
import com.alpha.ABC.Logisticts.DTO.TruckDTO;
import com.alpha.ABC.Logisticts.Entity.Truck;
import com.alpha.ABC.Logisticts.Exceptions.TruckIsAlreadyPresentException;
import com.alpha.ABC.Logisticts.Exceptions.TruckIsNotFoundException;
import com.alpha.ABC.Logisticts.Repository.Truckrepository;
@Service
public class TruckService {
	
	@Autowired
	Truckrepository truckrepository;

	public ResponseEntity<ResponseStructure<Truck>> savetruck(TruckDTO truckDTO) {
		
		Optional<Truck> optionaltruck = truckrepository.findById(truckDTO.getId());
		
		if(optionaltruck.isPresent()) {
			throw new TruckIsAlreadyPresentException();
		}
		
		Truck truck = new Truck();
		truck.setId(truckDTO.getId());
		truck.setName(truckDTO.getName());
		truck.setNumber(truckDTO.getNumber());
		truck.setCapacity(truckDTO.getCapacity());
		truck.setStatus(truckDTO.getStatus());
		
		truckrepository.save(truck);
		
		ResponseStructure<Truck> rsStructure = new ResponseStructure<Truck>();
		rsStructure.setStatuscode(HttpStatus.CREATED.value());
		rsStructure.setMessage("Truck saved");
		rsStructure.setData(truck);
		return new ResponseEntity<ResponseStructure<Truck>>(rsStructure,HttpStatus.CREATED);
		
		
	}

	public ResponseEntity<ResponseStructure<Truck>> findtruckbyid(int id) {
		
		Truck truckfound = truckrepository.findById(id).orElseThrow(()->new TruckIsNotFoundException());
		
		ResponseStructure<Truck> resStructure = new ResponseStructure<Truck>();
		resStructure.setStatuscode(HttpStatus.FOUND.value());
		resStructure.setMessage("Truck with id :"+id+" is found");
		resStructure.setData(truckfound);
		
		return new ResponseEntity<ResponseStructure<Truck>>(resStructure,HttpStatus.FOUND);
	}

	public ResponseEntity<ResponseStructure<Truck>> deletetruckbyid(int id) {
		
		Truck truckfound = truckrepository.findById(id).orElseThrow(()->new TruckIsNotFoundException());
		
		truckrepository.delete(truckfound);
		
		ResponseStructure<Truck> resStructure= new ResponseStructure<Truck>();
		resStructure.setStatuscode(HttpStatus.FOUND.value());
		resStructure.setMessage("Truck with id :"+id+ "is deleted");
		resStructure.setData(truckfound);
		
		return new ResponseEntity<ResponseStructure<Truck>>(resStructure,HttpStatus.FOUND);
	}

}
