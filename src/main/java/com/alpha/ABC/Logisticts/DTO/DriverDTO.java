package com.alpha.ABC.Logisticts.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class DriverDTO {

	@NotNull(message = "ID cannot be null")
	@Min(value = 1, message = "ID must be greater than 0")
	private int id;

	@NotBlank(message = "Name cannot be empty")
	@Size(max = 100, message = "Name cannot exceed 100 characters")
	private String name;

	@NotNull(message = "Contact number cannot be null")
	@Min(value = 6000000000L, message = "Contact number must be a valid 10-digit mobile number")
	private long contact;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public long getContact() {
		return contact;
	}

	public void setContact(long contact) {
		this.contact = contact;
	}

	public DriverDTO(int id, String name, long contact) {
		super();
		this.id = id;
		this.name = name;
		this.contact = contact;
	}

	public DriverDTO() {
		super();
	}

}
