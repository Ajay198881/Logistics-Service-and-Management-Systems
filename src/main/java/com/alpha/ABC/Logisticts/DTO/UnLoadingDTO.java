package com.alpha.ABC.Logisticts.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class UnLoadingDTO {

	@NotBlank(message = "Date cannot be empty")
	@Pattern(regexp = "^\\d{4}-\\d{2}-\\d{2}$", message = "Date must be in the format yyyy-MM-dd (e.g., 2025-10-20)")
	private String date;

	@NotBlank(message = "Time cannot be empty")
	@Pattern(regexp = "^([01]\\d|2[0-3]):[0-5]\\d$", message = "Time must be in 24-hour format HH:mm (e.g., 14:30)")
	private String time;

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getTime() {
		return time;
	}

	public void setTime(String time) {
		this.time = time;
	}

	public UnLoadingDTO(String date, String time) {
		super();
		this.date = date;
		this.time = time;
	}

	public UnLoadingDTO() {
		super();
	}

}
