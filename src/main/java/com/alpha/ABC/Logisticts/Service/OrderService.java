package com.alpha.ABC.Logisticts.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.alpha.ABC.Logisticts.DTO.LaodingDTO;
import com.alpha.ABC.Logisticts.DTO.OrderDTO;
import com.alpha.ABC.Logisticts.DTO.ResponseStructure;

import com.alpha.ABC.Logisticts.DTO.UnLoadingDTO;
import com.alpha.ABC.Logisticts.Entity.Address;
import com.alpha.ABC.Logisticts.Entity.Cargo;

import com.alpha.ABC.Logisticts.Entity.Loading;
import com.alpha.ABC.Logisticts.Entity.Order;
import com.alpha.ABC.Logisticts.Entity.Truck;
import com.alpha.ABC.Logisticts.Entity.UnLoading;
import com.alpha.ABC.Logisticts.Exceptions.CargoIdIsAlreadyPresenrException;
import com.alpha.ABC.Logisticts.Exceptions.CargoWeightIsMorethanTruckCapacityException;
import com.alpha.ABC.Logisticts.Exceptions.CarrierNotfoundException;
import com.alpha.ABC.Logisticts.Exceptions.LaodingIdAndUnloadingIdMustbeDifferentException;
import com.alpha.ABC.Logisticts.Exceptions.LoadingAddressIdIsNotFound;
import com.alpha.ABC.Logisticts.Exceptions.LoadingNotassignedException;
import com.alpha.ABC.Logisticts.Exceptions.OrderIdIsAlreadyPresentException;
import com.alpha.ABC.Logisticts.Exceptions.OrderIdIsNotFoundException;
import com.alpha.ABC.Logisticts.Exceptions.OrderIsNotPlacedYetException;
import com.alpha.ABC.Logisticts.Exceptions.TruckIdNotFoundException;
import com.alpha.ABC.Logisticts.Exceptions.UnloadingIdIsNotFoundException;
import com.alpha.ABC.Logisticts.Repository.AddressRepository;
import com.alpha.ABC.Logisticts.Repository.CargoRepository;
import com.alpha.ABC.Logisticts.Repository.CarrierRepository;
import com.alpha.ABC.Logisticts.Repository.OrderRepository;
import com.alpha.ABC.Logisticts.Repository.Truckrepository;

@Service
public class OrderService {

	@Autowired
	OrderRepository orderrepository;

	@Autowired
	AddressRepository addressrepository;

	@Autowired
	CargoRepository cargorepository;

	@Autowired
	Truckrepository truckrepository;

	@Autowired
	CarrierRepository carrierRepository;

	@Autowired
	MailService mailService;

	public ResponseEntity<ResponseStructure<Order>> plceorder(OrderDTO orderdto) {

		Optional<Order> foundorder = orderrepository.findById(orderdto.getId());

		if (foundorder.isPresent()) {
			throw new OrderIdIsAlreadyPresentException();
		}

		if (orderdto.getLoadingaddressid() == orderdto.getUnloadingaddressid()) {
			throw new LaodingIdAndUnloadingIdMustbeDifferentException();
		}
		Order order = new Order();
		order.setId(orderdto.getId());
		order.setOrderdate(orderdto.getOrderdate());

		int cost = 10 * (orderdto.getCargoweight() * orderdto.getCargocount());

		order.setCost(cost);

		Optional<Cargo> cargoidfound = cargorepository.findById(orderdto.getCargoid());

		if (cargoidfound.isPresent()) {
			throw new CargoIdIsAlreadyPresenrException();
		}

		Cargo cargo = new Cargo();

		cargo.setId(orderdto.getCargoid());
		cargo.setName(orderdto.getCargoname());
		cargo.setDescription(orderdto.getCargodescription());
		cargo.setWeight(orderdto.getCargoweight());
		cargo.setCount(orderdto.getCargocount());

		order.setCargo(cargo);

		Loading loading = new Loading();
		Address loadingaddress = addressrepository.findById(orderdto.getLoadingaddressid())
				.orElseThrow(() -> new LoadingAddressIdIsNotFound());

		loading.setAddress(loadingaddress);

		order.setLoading(loading);

		UnLoading unloading = new UnLoading();
		Address unloadingaddress = addressrepository.findById(orderdto.getUnloadingaddressid())
				.orElseThrow(() -> new UnloadingIdIsNotFoundException());

		unloading.setAddress(unloadingaddress);

		order.setUnloading(unloading);

		order.setMail(orderdto.getMail());

		Order or = orderrepository.save(order);

		String subject = " ORDER PLACED";
		String Content = "Your Order placed from" + order.getLoading().getAddress().getCity() + " To "
				+ order.getUnloading().getAddress().getCity() + " for the Cost of " + order.getCost();

		mailService.SendMail(order.getMail(), subject, Content);

		ResponseStructure<Order> resStructure = new ResponseStructure<Order>();
		resStructure.setStatuscode(HttpStatus.CREATED.value());
		resStructure.setMessage("Order is placed successfully");
		resStructure.setData(or);

		return new ResponseEntity<ResponseStructure<Order>>(resStructure, HttpStatus.CREATED);
	}

	public ResponseEntity<ResponseStructure<Order>> updateorderbyid(int orderid, int truckid) {

		Order order = orderrepository.findById(orderid).orElseThrow(() -> new OrderIsNotPlacedYetException());

//		if(!order.getStatus().equals("Placed")) {
//			throw new OrderIsNotPlacedYetException();
//		}

		Truck truck = truckrepository.findById(truckid).orElseThrow(() -> new TruckIdNotFoundException());

		Cargo cargo = order.getCargo();

		if (truck.getCapacity() > cargo.getWeight() * cargo.getCount()) {

			order.setCarrier(truck.getCarrier());

			int total = truck.getCapacity();
			total = truck.getCapacity() - cargo.getWeight() * cargo.getCount();

			truck.setCapacity(total);
			truckrepository.save(truck);

		} else {
			throw new CargoWeightIsMorethanTruckCapacityException();
		}

		Order order2 = orderrepository.save(order);

		String subject = " CARRIER ASSIGNED FOR YOUR ORDER";
		String Content = "CarrierName: " + order.getCarrier().getName() + "\nPhoneNumber : "
				+ order.getCarrier().getContact() + "\n He is TakeCare f your Order";
		mailService.SendMail(order.getMail(), subject, Content);

		ResponseStructure<Order> responseStructure = new ResponseStructure<Order>();
		responseStructure.setStatuscode(HttpStatus.FOUND.value());
		responseStructure.setMessage("Order Updated Successfully");
		responseStructure.setData(order2);

		return new ResponseEntity<ResponseStructure<Order>>(responseStructure, HttpStatus.FOUND);

	}

	public ResponseEntity<ResponseStructure<Order>> updateorderloading(int orderid, LaodingDTO loadingdto) {

		Order order = orderrepository.findById(orderid).orElseThrow(() -> new OrderIdIsNotFoundException());

		if (!order.getStatus().equals("Placed")) {
			throw new OrderIsNotPlacedYetException();
		}
		if (order.getCarrier() == null) {
			throw new CarrierNotfoundException();
		}

		order.getLoading().setDate(loadingdto.getDate());
		order.getLoading().setTime(loadingdto.getTime());
		order.setStatus("pending");

		Order o = orderrepository.save(order);

		String subject = " Your Order is pending";
		String Content = "Your Order placed from" + order.getLoading().getAddress().getCity() + " To "
				+ order.getUnloading().getAddress().getCity() + " for the Cost of " + order.getCost();
		mailService.SendMail(order.getMail(), subject, Content);

		ResponseStructure<Order> responseStructure = new ResponseStructure<Order>();
		responseStructure.setStatuscode(HttpStatus.FOUND.value());
		responseStructure.setMessage("Order inside loading entity is updated successfully");
		responseStructure.setData(o);
		return new ResponseEntity<ResponseStructure<Order>>(responseStructure, HttpStatus.FOUND);

	}

	public ResponseEntity<ResponseStructure<Order>> updateorderUnloading(int orderid, UnLoadingDTO unLoadingDTO) {

		Order order = orderrepository.findById(orderid).orElseThrow(() -> new OrderIdIsNotFoundException());

		if(!order.getStatus().equals("Placed")) {
			throw new OrderIsNotPlacedYetException();
		}
		else if(order.getCarrier() == null) {
			throw new CarrierNotfoundException();
		}
		else if(!order.getStatus().equals("pending")) {
			throw new LoadingNotassignedException();
		}

		order.getUnloading().setDate(unLoadingDTO.getDate());
		order.getUnloading().setTime(unLoadingDTO.getTime());
		order.setStatus("Delivered");

		Order o = orderrepository.save(order);

		String subject = " Your Order is Delivered";
		String Content = "Your Order placed from" + order.getLoading().getAddress().getCity() + " To "
				+ order.getUnloading().getAddress().getCity() + " for the Cost of " + order.getCost();
		mailService.SendMail(order.getMail(), subject, Content);

		ResponseStructure<Order> responseStructure = new ResponseStructure<Order>();
		responseStructure.setStatuscode(HttpStatus.FOUND.value());
		responseStructure.setMessage("Order inside UnLoading entity is updated successfully");
		responseStructure.setData(o);
		return new ResponseEntity<ResponseStructure<Order>>(responseStructure, HttpStatus.FOUND);

	}

	public ResponseEntity<ResponseStructure<Order>> CancelOrder(int orderid) {

		Order order = orderrepository.findById(orderid).orElseThrow(() -> new OrderIdIsNotFoundException());

		if (order.getStatus().equals("Placed")) {

			order.setStatus("Cancelled");
		}

		orderrepository.save(order);
		String subject = " Your Order is Cancelled";
		String Content = "Your Order Cancelled for" + order.getLoading().getAddress().getCity() + " To "
				+ order.getUnloading().getAddress().getCity() + " for the Cost of " + order.getCost();
		mailService.SendMail(order.getMail(), subject, Content);

		ResponseStructure<Order> responseStructure = new ResponseStructure<Order>();
		responseStructure.setStatuscode(HttpStatus.GONE.value());
		responseStructure.setMessage("Your order with " + order.getId() + " is Cancelled");
		responseStructure.setData(order);

		return new ResponseEntity<ResponseStructure<Order>>(responseStructure, HttpStatus.GONE);

	}

}
