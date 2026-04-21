package com.showtime.theatre_service.dto;

import jakarta.persistence.Column;

public class TheatreAdminRegisterRequestDTO {
	
	@Column(nullable = false)
	private String name;
	
	@Column(unique = true,nullable = false)
    private String email;
	
	@Column(unique = true,nullable = false)
    private String address;
    
	@Column(nullable = false)
    private String city;
    
	@Column(nullable = false)
    private String doc;
    
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getDoc() {
		return doc;
	}
	public void setDoc(String doc) {
		this.doc = doc;
	}
    
    
}
