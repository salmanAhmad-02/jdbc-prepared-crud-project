package com.jdbc_prepared_crud_project_dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class ProductRequestDto {
	
	private int id;
	private String name;
	private double price;
	private LocalDate mfgDate;
	private LocalDate expDate;
	private LocalDateTime registraDateTime;
	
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
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public LocalDate getMfgDate() {
		return mfgDate;
	}
	public void setMfgDate(LocalDate mfgDate) {
		this.mfgDate = mfgDate;
	}
	public LocalDate getExpDate() {
		return expDate;
	}
	public void setExpDate(LocalDate expDate) {
		this.expDate = expDate;
	}
	public LocalDateTime getRegistraDateTime() {
		return registraDateTime;
	}
	public void setRegistraDateTime(LocalDateTime registraDateTime) {
		this.registraDateTime = registraDateTime;
	}
	@Override
	public String toString() {
		return "ProductRequestDto [id=" + id + ", name=" + name + ", price=" + price + ", mfgDate=" + mfgDate
				+ ", expDate=" + expDate + "]";
	}
}
