package com.showtime.bookingservice.dto;

import java.util.List;

import lombok.Data;

@Data
public class BookingRequestDTO {
	
	private Integer user_id;
	private Integer show_id;
	private List<Integer> seat_id;
	public Integer getUser_id() {
		return user_id;
	}
	public void setUser_id(Integer user_id) {
		this.user_id = user_id;
	}
	public Integer getShow_id() {
		return show_id;
	}
	public void setShow_id(Integer show_id) {
		this.show_id = show_id;
	}
	public List<Integer> getSeat_id() {
		return seat_id;
	}
	public void setSeat_id(List<Integer> seat_id) {
		this.seat_id = seat_id;
	}
	
	

}
