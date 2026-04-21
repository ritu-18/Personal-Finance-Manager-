package com.showtime.show_service.entity;

import java.time.LocalTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Data;

@Entity
@Data
public class Screen {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="screen_id")
	private Long screenId;
	
	private String screen_name;
	private LocalTime screen_time;
	private String format_supported;
	
	@Autowired
	@ManyToOne
	private Theatre theatre;
	
	@Autowired
	@OneToMany
	private List<Category> category;

	public Long getScreenId() {
		return screenId;
	}

	public void setScreenId(Long screenId) {
		this.screenId = screenId;
	}

	public String getScreen_name() {
		return screen_name;
	}

	public void setScreen_name(String screen_name) {
		this.screen_name = screen_name;
	}

	public LocalTime getScreen_time() {
		return screen_time;
	}

	public void setScreen_time(LocalTime screen_time) {
		this.screen_time = screen_time;
	}

	public String getFormat_supported() {
		return format_supported;
	}

	public void setFormat_supported(String format_supported) {
		this.format_supported = format_supported;
	}

	public Theatre getTheatre() {
		return theatre;
	}

	public void setTheatre(Theatre theatre) {
		this.theatre = theatre;
	}

	public List<Category> getCategory() {
		return category;
	}

	public void setCategory(List<Category> category) {
		this.category = category;
	}
	
}
