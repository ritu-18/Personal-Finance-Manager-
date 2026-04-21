package com.showtime.show_service.dto;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import com.showtime.show_service.entity.Category;

import lombok.Data;

@Data
public class ShowDTO {

	private LocalDate show_date;

	private LocalTime show_time;
	private String languages;
	
	private String title;
	
	private Long screen_id;

	private List<Category> category;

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

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public Long getScreen_id() {
		return screen_id;
	}

	public void setScreen_id(Long screen_id) {
		this.screen_id = screen_id;
	}

	public List<Category> getCategory() {
		return category;
	}

	public void setCategory(List<Category> category) {
		this.category = category;
	}
	
	
}
