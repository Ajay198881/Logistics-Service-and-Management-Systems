package com.alpha.ABC.Logisticts.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alpha.ABC.Logisticts.DTO.DriverDTO;

import com.alpha.ABC.Logisticts.DTO.LaodingDTO;
import com.alpha.ABC.Logisticts.DTO.ResponseStructure;
import com.alpha.ABC.Logisticts.DTO.TruckDTO;
import com.alpha.ABC.Logisticts.DTO.UnLoadingDTO;
import com.alpha.ABC.Logisticts.Entity.Address;
import com.alpha.ABC.Logisticts.Entity.Carrier;
import com.alpha.ABC.Logisticts.Entity.Driver;
import com.alpha.ABC.Logisticts.Entity.Order;
import com.alpha.ABC.Logisticts.Entity.Truck;
import com.alpha.ABC.Logisticts.Service.AddressService;
import com.alpha.ABC.Logisticts.Service.CarrierService;
import com.alpha.ABC.Logisticts.Service.DriverService;
import com.alpha.ABC.Logisticts.Service.OrderService;
import com.alpha.ABC.Logisticts.Service.TruckService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/admin")
public class AdminController {

	@Autowired
	AddressService addressservice;
	
	@Autowired
	CarrierService carrierservice;
	
	@Autowired
	TruckService truckservice;
	
	@Autowired
	DriverService driverservice;
	
	@Autowired
	OrderService orderService;
	
	@PostMapping("/saveaddress")
	public ResponseEntity<ResponseStructure<Address>> saveAddress(@RequestBody @Valid Address address) {
		return addressservice.saveAddress(address);
	}
	
	@GetMapping("/findaddressbyid/{id}")
	public ResponseEntity<ResponseStructure<Address>> findAddressById(@PathVariable @Valid int id) {
		
		return addressservice.findAddressById(id);
	}
	
	
	@DeleteMapping("/deleteaddressbyid/{id}")
	public ResponseEntity<ResponseStructure<Address>> deleteAddressById(@PathVariable @Valid int id) {
		
		return addressservice.deleteAddressById(id);
	}
	
	
	
	
	@PostMapping("/savecarrier")
	public ResponseEntity<ResponseStructure<Carrier>> savecarrier(@RequestBody @Valid Carrier carrier) {
		 return carrierservice.savecarrier(carrier);
	}
	
	@GetMapping("/findcarrierbyid/{id}")
	public ResponseEntity<ResponseStructure<Carrier>> findcarrierbyid(@PathVariable @Valid int id) {
		return carrierservice.findcarrierbyid(id);
	}
	
	@DeleteMapping("/deletecarrierbyid/{id}")
	public ResponseEntity<ResponseStructure<Carrier>> deletecarrierbyid(@PathVariable @Valid int id) {
		return carrierservice.deletecarrierbyid(id);
	}
	
	@PostMapping("/savetruck")
	public ResponseEntity<ResponseStructure<Truck>> savetruck(@RequestBody @Valid TruckDTO truckDTO) {
		
		return truckservice.savetruck(truckDTO);
	}
	
	@GetMapping("/findtruckbyid/{id}")
	public ResponseEntity<ResponseStructure<Truck>> findtruckbyid(@PathVariable @Valid int id) {
		return truckservice.findtruckbyid(id);
	}
	
	@DeleteMapping("/deletetruckbyid/{id}")
	public ResponseEntity<ResponseStructure<Truck>> deletetruckbyid(@PathVariable @Valid int id) {
		return truckservice.deletetruckbyid(id);
	}
	
	
	@PostMapping("/savedriver")
	public ResponseEntity<ResponseStructure<Driver>> savedriver(@RequestBody @Valid DriverDTO driverdto) {
		
		return driverservice.savedriver(driverdto);
	}
	
	@GetMapping("/finddriverbyid/{id}")
	public ResponseEntity<ResponseStructure<Driver>> finddriverbyid(@PathVariable @Valid int id) {
		return driverservice.finddriverbyid(id);
	}
	
	@DeleteMapping("/deletedriverbyid/{id}")
	public ResponseEntity<ResponseStructure<Driver>> deletedriverbyid(@PathVariable @Valid int id) {
		return driverservice.deletedriverbyid(id);
	}
	
	@PutMapping("/updatedriver/{driverid}/assigncarrier/{carrierid}/assigntruck/{truckid}")
	public ResponseEntity<ResponseStructure<Driver>> UpdateDriverById(@PathVariable @Valid int driverid, @PathVariable @Valid int carrierid, @PathVariable @Valid int truckid) {
		return driverservice.updatedriverbyid(driverid,carrierid,truckid);
	}
	
	@PutMapping("/updateorder/{orderid}/assigncarrier/{truckid}")
	public ResponseEntity<ResponseStructure<Order>> updateorderbyid(@PathVariable @Valid int orderid, @PathVariable @Valid int truckid) {
		
		return orderService.updateorderbyid(orderid,truckid);
	}
	
	@PutMapping("/updateorder/{orderid}/updateloading")
	public ResponseEntity<ResponseStructure<Order>> updateorderloading(@PathVariable @Valid int orderid,@RequestBody @Valid LaodingDTO loadingdto) {
		
		return orderService.updateorderloading(orderid,loadingdto);
	}
	
	@PutMapping("/updateorder/{orderid}/updateunloading")
	public ResponseEntity<ResponseStructure<Order>> updateorderUnloading(@PathVariable @Valid int orderid, @RequestBody @Valid UnLoadingDTO unLoadingDTO) {
		
		return orderService.updateorderUnloading(orderid,unLoadingDTO);
	}
	
	
	
	
	
	
	
	
	
}
