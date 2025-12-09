package com.alpha.ABC.Logisticts.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class OrderDTO {

	@NotNull(message = "ID cannot be null")
	@Min(value = 1, message = "ID must be greater than 0")
	private int id;
	
	@NotBlank(message = "Order date cannot be empty")
	private String orderdate;
	
	@NotNull(message = "Cargo ID cannot be null")
	@Min(value = 1, message = "Cargo ID must be greater than 0")
	private int cargoid;
	
	@NotBlank(message = "Cargo name cannot be empty")
	@Size(max = 100, message = "Cargo name cannot exceed 100 characters")
	private String cargoname;
	
	@NotBlank(message = "Cargo description cannot be empty")
	@Size(max = 500, message = "Cargo description cannot exceed 500 characters")
	private String cargodescription;
	
	@NotNull(message = "Cargo weight cannot be null")
	@Min(value = 1, message = "Cargo weight must be greater than 0")
	private int cargoweight;
	
	@NotNull(message = "Cargo count cannot be null")
	@Min(value = 1, message = "Cargo count must be greater than 0")
	private int cargocount;
	
	@NotNull(message = "Loading address ID cannot be null")
	@Min(value = 1, message = "Loading address ID must be greater than 0")
	private int loadingaddressid;
	
	@NotNull(message = "Unloading address ID cannot be null")
	@Min(value = 1, message = "Unloading address ID must be greater than 0")
	private int unloadingaddressid;
	
	@NotBlank(message = "Email cannot be empty")
	@Email(message = "Email should be valid")
	@Pattern(regexp = "^[A-Za-z0-9._%+-]+@gmail\\.com$", message = "Only Gmail addresses allowed")
	private String mail;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getOrderdate() {
		return orderdate;
	}

	public void setOrderdate(String orderdate) {
		this.orderdate = orderdate;
	}

	public int getCargoid() {
		return cargoid;
	}

	public void setCargoid(int cargoid) {
		this.cargoid = cargoid;
	}

	public String getCargoname() {
		return cargoname;
	}

	public void setCargoname(String cargoname) {
		this.cargoname = cargoname;
	}

	public String getCargodescription() {
		return cargodescription;
	}

	public void setCargodescription(String cargodescription) {
		this.cargodescription = cargodescription;
	}

	public int getCargoweight() {
		return cargoweight;
	}

	public void setCargoweight(int cargoweight) {
		this.cargoweight = cargoweight;
	}

	public int getCargocount() {
		return cargocount;
	}

	public void setCargocount(int cargocount) {
		this.cargocount = cargocount;
	}

	public int getLoadingaddressid() {
		return loadingaddressid;
	}

	public void setLoadingaddressid(int loadingaddressid) {
		this.loadingaddressid = loadingaddressid;
	}

	public int getUnloadingaddressid() {
		return unloadingaddressid;
	}

	public void setUnloadingaddressid(int unloadingaddressid) {
		this.unloadingaddressid = unloadingaddressid;
	}

	public String getMail() {
		return mail;
	}

	public void setMail(String mail) {
		this.mail = mail;
	}

	public OrderDTO(int id, String orderdate, int cargoid, String cargoname, String cargodescription, int cargoweight,
			int cargocount, int loadingaddressid, int unloadingaddressid, String mail) {
		super();
		this.id = id;
		this.orderdate = orderdate;
		this.cargoid = cargoid;
		this.cargoname = cargoname;
		this.cargodescription = cargodescription;
		this.cargoweight = cargoweight;
		this.cargocount = cargocount;
		this.loadingaddressid = loadingaddressid;
		this.unloadingaddressid = unloadingaddressid;
		this.mail = mail;
	}

	public OrderDTO() {
		super();
	}

}