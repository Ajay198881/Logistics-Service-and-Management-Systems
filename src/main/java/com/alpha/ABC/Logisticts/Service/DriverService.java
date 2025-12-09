package com.alpha.ABC.Logisticts.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.alpha.ABC.Logisticts.DTO.DriverDTO;
import com.alpha.ABC.Logisticts.DTO.ResponseStructure;
import com.alpha.ABC.Logisticts.Entity.Carrier;
import com.alpha.ABC.Logisticts.Entity.Driver;
import com.alpha.ABC.Logisticts.Entity.Truck;
import com.alpha.ABC.Logisticts.Exceptions.CarrierIdIsnotFoundexception;
import com.alpha.ABC.Logisticts.Exceptions.DriverIdIsNotFoundException;
import com.alpha.ABC.Logisticts.Exceptions.DriverIsalreadyPresentException;
import com.alpha.ABC.Logisticts.Exceptions.DriverNotFoundException;
import com.alpha.ABC.Logisticts.Exceptions.TruckIdIsNotFoundException;
import com.alpha.ABC.Logisticts.Repository.CarrierRepository;
import com.alpha.ABC.Logisticts.Repository.DriverRepository;
import com.alpha.ABC.Logisticts.Repository.Truckrepository;

@Service
public class DriverService {

	@Autowired
	DriverRepository driverrepository;
	
	@Autowired
	Truckrepository truckrepository;
	
	@Autowired
	CarrierRepository carrierRepository;
	
	public ResponseEntity<ResponseStructure<Driver>> savedriver(DriverDTO driverdto) {
		
		Optional<Driver> optionaldriver = driverrepository.findById(driverdto.getId());
		
		if(optionaldriver.isPresent()) {
			throw new DriverIsalreadyPresentException();
		}
		
		Driver driver = new Driver();
		driver.setId(driverdto.getId());
		driver.setName(driverdto.getName());
		driver.setContact(driverdto.getContact());
		
		Driver savedDriver=driverrepository.save(driver);
		
		ResponseStructure<Driver> reStructure = new ResponseStructure<Driver>();
		reStructure.setStatuscode(HttpStatus.CREATED.value());
		reStructure.setMessage("Driver Stored");
		reStructure.setData(savedDriver);
		
		return new ResponseEntity<ResponseStructure<Driver>>(reStructure,HttpStatus.CREATED);
		
	}

	public ResponseEntity<ResponseStructure<Driver>> finddriverbyid(int id) {
		
		Driver driverfound = driverrepository.findById(id).orElseThrow(()->new DriverNotFoundException());
	
	    ResponseStructure<Driver> resStructure = new ResponseStructure<Driver>();
	    resStructure.setStatuscode(HttpStatus.FOUND.value());
	    resStructure.setMessage("Driver with id :"+id+" is found");
	    resStructure.setData(driverfound);
	    
	    return new ResponseEntity<ResponseStructure<Driver>>(resStructure,HttpStatus.FOUND);
	
	
	
	}

	public ResponseEntity<ResponseStructure<Driver>> deletedriverbyid(int id) {
		
		Driver driverfound = driverrepository.findById(id).orElseThrow(()->new DriverNotFoundException());
	
	    driverrepository.delete(driverfound);
	    
	    ResponseStructure<Driver> resStructure = new ResponseStructure<Driver>();
	    resStructure.setStatuscode(HttpStatus.FOUND.value());
	    resStructure.setMessage("Driver with id :"+id+" is Deleted");
	    resStructure.setData(driverfound);
	    
	    return new ResponseEntity<ResponseStructure<Driver>>(resStructure,HttpStatus.FOUND);
	
	
	}

	public ResponseEntity<ResponseStructure<Driver>> updatedriverbyid(int driverid, int carrierid, int truckid) {
		
		Truck truckadd=truckrepository.findById(truckid).orElseThrow(()->new TruckIdIsNotFoundException());
		Driver driveradd=driverrepository.findById(driverid).orElseThrow(()->new DriverIdIsNotFoundException());
        Carrier carrieradd=carrierRepository.findById(carrierid).orElseThrow(()->new CarrierIdIsnotFoundexception());
	
	
        driveradd.setTruck(truckadd);
        driveradd.setCarrier(carrieradd);
        truckadd.setStatus("In use");
        truckadd.setCarrier(carrieradd);
        
       
        
        Driver dr=driverrepository.save(driveradd);
	
	     ResponseStructure<Driver> responseStructure = new ResponseStructure<Driver>();
	     responseStructure.setStatuscode(HttpStatus.FOUND.value());
	     responseStructure.setMessage("Driver is updated successfully");
	     responseStructure.setData(dr);
	     
	     return new ResponseEntity<ResponseStructure<Driver>>(responseStructure,HttpStatus.FOUND);
	
	
	
	}

}
