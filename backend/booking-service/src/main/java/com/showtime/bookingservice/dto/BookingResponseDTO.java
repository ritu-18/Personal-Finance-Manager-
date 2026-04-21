package com.showtime.bookingservice.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Stream;

import com.showtime.bookingservice.enums.BookingStatus;
import com.showtime.bookingservice.model.BookingSeat;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

@Data
public class BookingResponseDTO {

	private Integer bookingId;
	@Enumerated(EnumType.STRING)
	private BookingStatus status;
	private Double amount;
	private String orderId;
	public Integer getBookingId() {
		return bookingId;
	}
	public void setBookingId(Integer bookingId) {
		this.bookingId = bookingId;
	}
	public BookingStatus getStatus() {
		return status;
	}
	public void setStatus(BookingStatus status) {
		this.status = status;
	}
	public Double getAmount() {
		return amount;
	}
	public void setAmount(Double amount) {
		this.amount = amount;
	}
	public String getOrderId() {
		return orderId;
	}
	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}
	
	
	
    
}
