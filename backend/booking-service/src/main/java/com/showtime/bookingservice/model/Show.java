package com.showtime.bookingservice.model;


import java.time.LocalDate;
import java.time.LocalTime;

import com.showtime.bookingservice.enums.FormatSupported;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Entity
@Data
public class Show {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "show_id")
	private Integer show_id;
	
	@ManyToOne
	@JoinColumn(name = "movie_id")
	private Movie movie;
	
	@OneToOne
	@JoinColumn(name = "screen_id")
	private Screen screen;
	
	private LocalDate show_date;
	
	private LocalTime show_time;
	
	private String languages;

	public Integer getShow_id() {
		return show_id;
	}

	public void setShow_id(Integer show_id) {
		this.show_id = show_id;
	}

	public Movie getMovie() {
		return movie;
	}

	public void setMovie(Movie movie) {
		this.movie = movie;
	}

	public Screen getScreen() {
		return screen;
	}

	public void setScreen(Screen screen) {
		this.screen = screen;
	}

	public LocalDate getShow_date() {
		return show_date;
	}

	public void setShow_date(LocalDate show_date) {
		this.show_date = show_date;
	}

	public LocalTime getShow_time() {
		return show_time;
	}

	public void setShow_time(LocalTime show_time) {
		this.show_time = show_time;
	}

	public String getLanguages() {
		return languages;
	}

	public void setLanguages(String languages) {
		this.languages = languages;
	}
	
//	private double pricePerSeat;
	
	
}
