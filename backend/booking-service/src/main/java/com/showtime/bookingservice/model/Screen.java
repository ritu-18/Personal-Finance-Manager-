package com.showtime.bookingservice.model;

import java.time.LocalTime;

import com.showtime.bookingservice.enums.FormatSupported;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class Screen {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer screen_id;
	@ManyToOne
	@JoinColumn(name="theatre_id")
	private Theatre theatre;
	
	private LocalTime screen_time;
	@Enumerated(EnumType.STRING)
	private FormatSupported format_supported;
	public Integer getScreen_id() {
		return screen_id;
	}
	public void setScreen_id(Integer screen_id) {
		this.screen_id = screen_id;
	}
	public Theatre getTheatre() {
		return theatre;
	}
	public void setTheatre(Theatre theatre) {
		this.theatre = theatre;
	}
	public LocalTime getScreen_time() {
		return screen_time;
	}
	public void setScreen_time(LocalTime screen_time) {
		this.screen_time = screen_time;
	}
	public FormatSupported getFormat_supported() {
		return format_supported;
	}
	public void setFormat_supported(FormatSupported format_supported) {
		this.format_supported = format_supported;
	}
	
	
	

}
