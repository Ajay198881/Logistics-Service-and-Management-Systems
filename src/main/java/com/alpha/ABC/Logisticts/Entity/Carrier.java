package com.alpha.ABC.Logisticts.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
public class Carrier {

	@Id
	@NotNull(message = "ID cannot be null")
	@Min(value = 1, message = "ID must be greater than 0")
	private int id;

	@NotBlank(message = "Name cannot be empty")
	@Size(max = 100, message = "Name cannot exceed 100 characters")
	private String name;

	@NotBlank(message = "Email cannot be empty")
	@Email(message = "Please enter a valid email address")
	private String mail;

	@NotNull(message = "Contact number cannot be null")
	@Pattern(regexp = "^[6-9][0-9]{9}$", message = "Contact number must be a valid 10-digit Indian mobile number")
	private String contact;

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

	public String getMail() {
		return mail;
	}

	public void setMail(String mail) {
		this.mail = mail;
	}

	public String getContact() {
		return contact;
	}

	public void setContact(String contact) {
		this.contact = contact;
	}

	public Carrier() {
		super();
	}

	public Carrier(int id, String name, String mail, String contact) {
		super();
		this.id = id;
		this.name = name;
		this.mail = mail;
		this.contact = contact;
	}

}
