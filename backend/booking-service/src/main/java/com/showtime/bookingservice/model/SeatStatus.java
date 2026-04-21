package com.showtime.bookingservice.model;

import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.showtime.bookingservice.enums.StatusSeat;

import jakarta.annotation.Generated;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;


@Entity
@Data
public class SeatStatus {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer seat_status_id;
	
	private String status;
	
	@Column(name = "locked_until")
	private LocalDateTime Locked_until;
	
	@ManyToOne
    @JoinColumn(name = "seat_id")
    private Seat seat;
	
	@ManyToOne
    @JoinColumn(name = "show_id")
    private Show show;
	
	@ManyToOne
    @JoinColumn(name = "locked_by_user_id")
	private User lockedByUser;

	public Integer getSeat_status_id() {
		return seat_status_id;
	}

	public void setSeat_status_id(Integer seat_status_id) {
		this.seat_status_id = seat_status_id;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public LocalDateTime getLocked_until() {
		return Locked_until;
	}

	public void setLocked_until(LocalDateTime locked_until) {
		Locked_until = locked_until;
	}

	public Seat getSeat() {
		return seat;
	}

	public void setSeat(Seat seat) {
		this.seat = seat;
	}

	public Show getShow() {
		return show;
	}

	public void setShow(Show show) {
		this.show = show;
	}

	public User getLockedByUser() {
		return lockedByUser;
	}

	public void setLockedByUser(User lockedByUser) {
		this.lockedByUser = lockedByUser;
	}
	
	

}
